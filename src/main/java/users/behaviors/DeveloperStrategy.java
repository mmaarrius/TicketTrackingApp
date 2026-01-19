package users.behaviors;

import fileio.CommandInput;
import simulation.Milestone;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.actions.Action;
import tickets.attributes.Status;
import users.Developer;
import users.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public final class DeveloperStrategy implements Strategy {
    @Override
    public List<Ticket> getVisibleTickets(final TicketTrackingSim sim,
                                          final CommandInput input) {
        List<Ticket> visibleTickets = new ArrayList<>();
        List<Milestone> milestones = sim.findMilestonesOfUser(input.getUsername());

        milestones.forEach(mst -> {
            mst.getTickets().forEach(ticket -> {
                if (ticket.getStatus() == Status.OPEN) {
                    visibleTickets.add(ticket);
                }
            });
        });

        visibleTickets.sort(
                Comparator.comparing(Ticket::getCreatedAt)
                        .thenComparingInt(Ticket::getId)
        );

        return visibleTickets;
    }

    @Override
    public List<Developer> getVisibleDevs(final TicketTrackingSim sim,
                                          final CommandInput input) {
        return List.of();
    }

    @Override
    public List<Milestone> getVisibleMilestones(final TicketTrackingSim sim, final User user) {
        List<Milestone> viewMilestones = sim.findMilestonesOfUser(user.getUsername());


        return viewMilestones.stream()
                .sorted(Comparator
                        .comparing(Milestone::getDueDate)
                        .thenComparing(Milestone::getName))
                .collect(Collectors.toList());
    }

    @Override
    public Map<Ticket, List<Action>> viewTicketHistory(final TicketTrackingSim sim,
                                                       final User user) {
        List<Ticket> allTickets = sim.getTickets();
        List<Ticket> visibleHistoryTickets = new ArrayList<>();
        allTickets.forEach(ticket -> {
            if (ticketIsEligibleForSeeingHistory(ticket, user.getUsername())) {
                visibleHistoryTickets.add(ticket);
            }
        });

        // Sort the tickets by createdAt and id
        visibleHistoryTickets.sort(
                Comparator.comparing(Ticket::getCreatedAt)
                        .thenComparingInt(Ticket::getId)
        );

        // Get the history of every ticket up until de-assigning of dev
        Map<Ticket, List<Action>> visibleHistories = new LinkedHashMap<>();
        visibleHistoryTickets.forEach(ticket -> {
            List<Action> visibleHistory = new ArrayList<>();
            for (Action action : ticket.getHistory()) {
                visibleHistory.add(action);
                if (action.getAction().equals("DE-ASSIGNED")
                        && action.getBy().equals(user.getUsername())) {
                    break;
                }
            }
            visibleHistories.put(ticket, visibleHistory);
        });
        return visibleHistories;
    }

    private boolean ticketIsEligibleForSeeingHistory(final Ticket ticket,
                                                     final String username) {
        // Check the assigner
        if (ticket.getAssignedTo() != null && ticket.getAssignedTo().equals(username)) {
            return true;
        }

        // Check if the user contributed to tke ticket
        for (Action action : ticket.getHistory()) {
            if (action.getBy().equals(username)) {
                return true;
            }
        }

        return false;
    }
}
