package simulation;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Getter;
import lombok.Setter;
import simulation.functionalities.notify.Observer;
import simulation.functionalities.notify.Subject;
import tickets.Ticket;
import tickets.attributes.BusinessPriority;
import tickets.attributes.Status;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Getter
public final class Milestone implements Subject {
    private final String name;
    private final List<String> blockingFor;
    private final String createdAt;
    private final String dueDate;
    private final List<Ticket> tickets;
    private final List<String> assignedDevs;
    private final String createdBy;
    @Setter
    private MilestoneStatus status;
    private boolean isBlocked;
    private int daysUntilDue;
    private int overdueBy;
    private double completionPercentage;

    private List<Observer> observers;

    private static final int TICKETS_PRIORITY_DURATION_DAYS = 3;
    private static final double MAX_SCORE = 100.0;

    private Milestone(final String name, final List<String> blockingFor, final String createdAt,
                     final String dueDate, final List<Ticket> tickets,
                      final List<String> assignedDevs, final String createdBy) {
        this.name = name;
        this.blockingFor = blockingFor;
        this.createdAt = createdAt;
        this.dueDate = dueDate;
        this.tickets = tickets;
        this.assignedDevs = assignedDevs;
        this.createdBy = createdBy;
        isBlocked = false;
        status = MilestoneStatus.ACTIVE;
        observers = new ArrayList<>();
    }

    /**
     * Create the milestone and add it to the app.
     * @param sim
     * @param name
     * @param blockingFor
     * @param createdAt
     * @param dueDate
     * @param tickets
     * @param assignedDevs
     * @param createdBy
     * @return
     */
    public static Milestone createMilestone(final TicketTrackingSim sim,
                                            final String name, final List<String> blockingFor,
                                            final String createdAt, final String dueDate,
                                            final List<Ticket> tickets,
                                            final List<String> assignedDevs,
                                            final String createdBy) {
        Milestone milestone = new Milestone(name, blockingFor, createdAt,
                dueDate, tickets, assignedDevs, createdBy);
        milestone.daysUntilDue = milestone.calculateDaysUntilDue(createdAt);
        milestone.overdueBy = milestone.calculateOverdueDays(createdAt);

        // Block the specified milestones
        for (String mst : blockingFor) {
            Milestone activeMst = sim.findMilestoneByName(mst);
            if (activeMst != null) {
                activeMst.block();
            }
        }

        for (Ticket t : tickets) {
            t.setParentMilestone(milestone);
        }

        // Adds the developers that will receive notifications
        for (String devName : assignedDevs) {
            Observer o = sim.findUserByName(devName);

            milestone.addObserver(o);
        }

        milestone.notify("New milestone " + milestone.getName()
        + " has been created with due date " + milestone.getDueDate() + ".");

        sim.addMilestone(milestone);

        return milestone;
    }

    @Override
    public void addObserver(final Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(final Observer o) {
        observers.remove(o);
    }

    @Override
    public void notify(final String st) {
        for (Observer o : observers) {
            o.update(st);
        }
    }

    /**
     * Transforms the milestone into readable JSON format.
     * @return
     */
    public ObjectNode toJson() {
        List<Integer> openTickets = tickets.stream()
                .filter(t -> t.getStatus() != Status.CLOSED)
                .map(Ticket::getId)
                .toList();

        List<Integer> closedTickets = tickets.stream()
                .filter(t -> t.getStatus() == Status.CLOSED)
                .map(Ticket::getId)
                .toList();

        List<Integer> ticketsId = tickets.stream()
                .map(Ticket::getId)
                .toList();

        ObjectMapper newMapper = new ObjectMapper();
        ArrayNode repartitions = newMapper.createArrayNode();
        for (String username : assignedDevs) {
            ObjectNode repartition = newMapper.createObjectNode();
            repartition.put("developer", username);

            List<Integer> assignedTickets = new ArrayList<>();
            for (Ticket ticket : tickets) {
                if (ticket.getAssignedTo() != null && ticket.getAssignedTo().equals(username)) {
                    assignedTickets.add(ticket.getId());
                }
            }

            repartition.putPOJO("assignedTickets", assignedTickets);
            repartitions.add(repartition);
        }



        ObjectNode milestone = newMapper.createObjectNode();
        milestone.put("name", name)
                .putPOJO("blockingFor", blockingFor)
                .put("dueDate", dueDate)
                .put("createdAt", createdAt)
                .putPOJO("tickets", ticketsId)
                .putPOJO("assignedDevs", assignedDevs)
                .put("createdBy", createdBy)
                .put("status", status.toString())
                .put("isBlocked", isBlocked)
                .put("daysUntilDue", daysUntilDue)
                .put("overdueBy", overdueBy)
                .putPOJO("openTickets", openTickets)
                .putPOJO("closedTickets", closedTickets)
                .put("completionPercentage", completionPercentage)
                .put("repartition", repartitions);

        return milestone;
    }

    /**
     * Tickets priority needs to be updated regularly.
     */
    private void updateTicketsPriority() {
        for (Ticket ticket : tickets) {
            ticket.increasePriority();
        }
    }

    private void doCriticalAllTickets() {
        for (Ticket ticket : tickets) {
            ticket.setBusinessPriority(BusinessPriority.CRITICAL);
        }
    }

    /**
     * The priority of the tickets are checked every day
     * and the developers will be notified if the due date is closed.
     * @param today
     */
    private void updatePriorityAndNotifyDevelopers(final String today) {
        int daysSinceCreation = calculateDaysBetween(createdAt, today) - 1;
        int leftDays = calculateDaysBetween(today, dueDate) - 1;
        // Update tickets priority every 3 days
        if (daysSinceCreation % TICKETS_PRIORITY_DURATION_DAYS == 0) {
            updateTicketsPriority();
        }


        if (leftDays == 1) {
            // Make all tickets critical
            doCriticalAllTickets();
            // Update all the developers
            notify("Milestone " + name + " is due tomorrow."
            + " All unresolved tickets are now CRITICAL.");
        }
    }

    private double calculateCompletion() {
        double closedTickets = 0;
        for (Ticket t : tickets) {
            if (t.getStatus() == Status.CLOSED) {
                closedTickets++;
            }
        }

        return (double) Math.round((closedTickets / tickets.size()) * MAX_SCORE) / MAX_SCORE;
    }

    private int calculateDaysBetween(final String smaller, final String bigger) {
        LocalDate currentTime = LocalDate.parse(smaller);
        LocalDate dueTime = LocalDate.parse(bigger);
        return (int) ChronoUnit.DAYS.between(currentTime, dueTime) + 1;
    }

    private int calculateDaysUntilDue(final String today) {
        int days = calculateDaysBetween(today, dueDate);
        return Math.max(days, 0);
    }

    private MilestoneStatus calculateStatus() {
        for (Ticket ticket : tickets) {
            if (ticket.getStatus() != Status.CLOSED) {
                return MilestoneStatus.ACTIVE;
            }
        }

        return MilestoneStatus.COMPLETED;
    }

    private int calculateOverdueDays(final String today) {
        int days = calculateDaysBetween(dueDate, today);
        return Math.max(days, 0);
    }

    /**
     * This method checks the milestone every day and
     * does all the necessary updates.
     * @param today
     */
    public void regularlyUpdate(final String today) {
        if (status != MilestoneStatus.ACTIVE) {
            return;
        }

        daysUntilDue = calculateDaysUntilDue(today);
        overdueBy = calculateOverdueDays(today);
        completionPercentage = calculateCompletion();

        status = calculateStatus();

        if (status == MilestoneStatus.ACTIVE && !isBlocked) {
            updatePriorityAndNotifyDevelopers(today);
        }
    }

    /**
     * Blocks the milestone. Automated changes will be stopped.
     */
    public void block() {
        isBlocked = true;
    }

    /**
     * Unblocks this milestone because the last required ticket in
     * the blocking milestone has been closed. Sends the notification
     * of unblocking or a special notification if the due date has already passed.
     * @param lastTicketId
     * @param today
     */
    public void unblock(final int lastTicketId, final String today) {
        isBlocked = false;

        if (calculateOverdueDays(today) > 0) {
            notify("Milestone " + name + " was unblocked after due date."
            + " All active tickets are now CRITICAL.");
        } else {
            notify("Milestone " + name + " is now unblocked as ticket "
            + lastTicketId + " has been CLOSED.");
        }
    }

    /**
     * Checks if the milestone still has tickets
     * that are not closed.
     * @return
     */
    public boolean hasTicketsForWork() {
        for (Ticket ticket : tickets) {
            if (!ticket.getStatus().equals(Status.CLOSED)) {
                return true;
            }
        }

        return false;
    }
}
