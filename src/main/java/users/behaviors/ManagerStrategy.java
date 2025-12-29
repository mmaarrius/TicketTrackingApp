package users.behaviors;

import fileio.CommandInput;
import simulation.Milestone;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.actions.Action;
import users.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.HashMap;


public final class ManagerStrategy implements Strategy {
    @Override
    public List<Ticket> getVisibleTickets(final TicketTrackingSim sim, final CommandInput input) {
        return sim.getTickets();
    }

    @Override
    public List<Milestone> getVisibleMilestones(final TicketTrackingSim sim, final User user) {
        List<Milestone> viewMilestones = new ArrayList<>();

        for (Milestone mst : sim.getMilestones()) {
            if (mst.getCreatedBy().equals(user.getUsername())) {
                viewMilestones.add(mst);
            }
        }

        return viewMilestones.stream()
                .sorted(Comparator
                        .comparing(Milestone::getDueDate)
                        .thenComparing(Milestone::getName))
                .toList();
    }

    @Override
    public Map<Ticket, List<Action>> viewTicketHistory(TicketTrackingSim sim, User user) {
        // Get the milestones created by the manager
        List<Milestone> visibleMilestones = user.viewMilestones(sim);
        List<Ticket> visibleTickets = new ArrayList<>();

        // Get the tickets from the milestones
        for (Milestone mst : visibleMilestones) {
            visibleTickets.addAll(mst.getTickets());
        }

        // Sort the tickets
        visibleTickets.sort(
                Comparator.comparing(Ticket::getCreatedAt)
                        .thenComparingInt(Ticket::getId)
        );

        // Filter the histories [no filter]
        Map<Ticket, List<Action>> visibleHistories = new HashMap<>();
        visibleTickets.forEach(ticket -> {
            visibleHistories.put(ticket, ticket.getHistory());
        });

        return visibleHistories;
    }
}
