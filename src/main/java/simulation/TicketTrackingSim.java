package simulation;

import factories.FilterFactory;
import factories.TicketFactory;
import factories.UserFactory;
import fileio.CommandInput;
import search.engine.SearchContext;
import search.engine.SearchEngine;
import tickets.attributes.BusinessPriority;
import tickets.attributes.ExpertiseArea;
import users.Developer;
import users.Seniority;
import users.SeniorityAccess;
import users.User;
import fileio.UserInput;
import lombok.Getter;
import lombok.Setter;
import tickets.Ticket;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public final class TicketTrackingSim {
    private final List<User> users;
    private final List<Ticket> tickets;
    private final UserFactory userFactory;
    private final TicketFactory ticketFactory;
    private final List<Milestone> milestones;
    private final FilterFactory filterFactory;

    private final Map<ExpertiseArea, List<ExpertiseArea>> expertiseCompMap = new HashMap<>();
    private final Map<Seniority, SeniorityAccess> seniorityCompMap = new HashMap<>();


    private final SearchEngine<Ticket> ticketSearchEngine;
    private final SearchEngine<Developer> devSearchEngine;
    @Setter
    private Stage stage;
    @Setter
    private String startTime;

    private static final int TESTING_DAYS_ALLOWED = 12;

    public TicketTrackingSim(final ArrayList<UserInput> usersInputList) {
        stage = Stage.TESTING_STAGE;
        userFactory = new UserFactory();
        ticketFactory = new TicketFactory();
        users = new ArrayList<>();
        tickets = new ArrayList<>();
        milestones = new ArrayList<>();
        filterFactory = new FilterFactory();


        // Add users
        for (UserInput userInput : usersInputList) {
            users.add(userFactory.create(userInput));
        }

        // Initiates the context for the search engines
        SearchContext context = new SearchContext(this);
        ticketSearchEngine = new SearchEngine<>(context);
        devSearchEngine = new SearchEngine<>(context);

        initExpertiseMap();
        initSeniorityMap();
    }

    /**
     * Create seniority map from the assignment.
     */
    private void initSeniorityMap() {
        seniorityCompMap.put(Seniority.JUNIOR, new SeniorityAccess(
                List.of("BUG", "UI_FEEDBACK"),
                List.of(BusinessPriority.LOW, BusinessPriority.MEDIUM)
        ));

        seniorityCompMap.put(Seniority.MID, new SeniorityAccess(
                List.of("BUG", "UI_FEEDBACK", "FEATURE_REQUEST"),
                List.of(BusinessPriority.LOW, BusinessPriority.MEDIUM, BusinessPriority.HIGH)
        ));

        seniorityCompMap.put(Seniority.SENIOR, new SeniorityAccess(
                List.of("BUG", "UI_FEEDBACK", "FEATURE_REQUEST"),
                List.of(BusinessPriority.LOW, BusinessPriority.MEDIUM,
                        BusinessPriority.HIGH, BusinessPriority.CRITICAL)
        ));
    }

    /**
     * Check if the developer has the access based on the map of seniority accesses
     * @param level
     * @param type
     * @param priority
     * @return
     */
    public boolean checkSeniorityAccess(final Seniority level, final String type,
                                        final BusinessPriority priority) {
        SeniorityAccess access = this.seniorityCompMap.get(level);

        if (access == null) {
            return false;
        }

        return access.canAccess(type, priority);
    }

    private void initExpertiseMap() {
        expertiseCompMap.put(ExpertiseArea.FRONTEND,
                List.of(ExpertiseArea.FRONTEND, ExpertiseArea.DESIGN));
        expertiseCompMap.put(ExpertiseArea.BACKEND,
                List.of(ExpertiseArea.BACKEND, ExpertiseArea.DB));
        expertiseCompMap.put(ExpertiseArea.FULLSTACK,
                List.of(ExpertiseArea.FRONTEND,
                        ExpertiseArea.BACKEND, ExpertiseArea.DEVOPS, ExpertiseArea.DESIGN,
                        ExpertiseArea.DB));
        expertiseCompMap.put(ExpertiseArea.DEVOPS,
                List.of(ExpertiseArea.DEVOPS));
        expertiseCompMap.put(ExpertiseArea.DESIGN,
                List.of(ExpertiseArea.DESIGN, ExpertiseArea.FRONTEND));
        expertiseCompMap.put(ExpertiseArea.DB,
                List.of(ExpertiseArea.DB));
    }

    /**
     * Add a ticket to the list of all tickets created.
     * @param ticket
     */
    public void addTicket(final Ticket ticket) {
        tickets.add(ticket);
    }

    /**
     * Add a milestone to the list of milestones.
     * @param milestone
     */
    public void addMilestone(final Milestone milestone) {
        milestones.add(milestone);
    }

    /**
     * Get a ticked by id.
     * @param id
     * @return the ticket
     */
    public Ticket findTicketById(final int id) {
        for (Ticket ticket : tickets) {
            if (ticket.getId() == id) {
                return ticket;
            }
        }
        return null;
    }

    /**
     * Get a user by name.
     * @param name
     * @return a user
     */
    public User findUserByName(final String name) {
        for (User user : users) {
            if (user.getUsername().equals(name)) {
                return user;
            }
        }
        return null;
    }

    /**
     * Get milestone by name.
     * @param name
     * @return
     */
    public Milestone findMilestoneByName(final String name) {
        for (Milestone milestone : milestones) {
            if (milestone.getName().equals(name)) {
                return milestone;
            }
        }
        return null;
    }

    /**
     * Find all the milestones containing a given user.
     * @param username
     * @return
     */
    public List<Milestone> findMilestonesOfUser(final String username) {
        List<Milestone> viewMilestones = new ArrayList<>();
        for (Milestone mst : milestones) {
            mst.getAssignedDevs().forEach(dev -> {
                if (dev.equals(username)) {
                    viewMilestones.add(mst);
                }
            });
        }

        return viewMilestones;
    }

    /**
     * The project enters to the next phase.
     */
    private void setNextStage() {
        switch (stage) {
            case TESTING_STAGE -> stage = Stage.IMPROVING_STAGE;
            case IMPROVING_STAGE -> stage = Stage.CHECKING_STAGE;
            default -> stage = Stage.STOPAPP_STAGE;
        }
    }

    /**
     * Check the current time and move the project
     * to the next phase if it's necessary.
     * @param currentTime
     */
    private void checkPhase(final String currentTime) {
        LocalDate startedDay = LocalDate.parse(startTime);
        LocalDate now = LocalDate.parse(currentTime);
        int daysBetween = (int) ChronoUnit.DAYS.between(startedDay, now) + 1;
        if (daysBetween >= TESTING_DAYS_ALLOWED) {
            setNextStage();
        }
    }

    /**
     * The app has to do changes every day to the tickets,
     * milestones, etc. This method is an entry point for these changes.
     * Call it every day.
     * @param today
     */
    public void doAutomateChangesForThisDay(final String today) {
        checkPhase(today);

        for (Milestone mst : milestones) {
            mst.regularlyUpdate(today);
        }

    }

    /**
     * Closes this milestone and unblocks all the blocked milestones.
     * Sends notifications.
     * @param milestone this milestone
     * @param input for notifications
     */
    public void closeMilestone(final Milestone milestone, final CommandInput input) {
        for (String blockedMstName : milestone.getBlockingFor()) {
            Milestone blockedMst = findMilestoneByName(blockedMstName);

            blockedMst.unblock(input.getTicketID(), input.getTimestamp());
        }
        milestone.regularlyUpdate(input.getTimestamp());
        milestone.setStatus(MilestoneStatus.COMPLETED);
    }
}
