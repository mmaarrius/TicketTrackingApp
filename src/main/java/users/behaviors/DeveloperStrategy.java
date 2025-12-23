package users.behaviors;

import fileio.CommandInput;
import simulation.Milestone;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.attributes.Status;
import users.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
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

        return visibleTickets;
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
}
