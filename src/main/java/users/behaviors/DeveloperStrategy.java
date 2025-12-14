package users.behaviors;

import fileio.CommandInput;
import simulation.Milestone;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import users.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public final class DeveloperStrategy implements Strategy {
    @Override
    public List<Ticket> getVisibleTickets(final TicketTrackingSim sim,
                                          final CommandInput input) {
        return List.of();
    }

    @Override
    public List<Milestone> getVisibleMilestones(final TicketTrackingSim sim, final User user) {
        List<Milestone> viewMilestones = new ArrayList<>();

        for (Milestone mst : sim.getMilestones()) {
            if (mst.getAssignedDevs().contains(user.getUsername())) {
                viewMilestones.add(mst);
            }
        }

        return viewMilestones.stream()
                .sorted(Comparator
                        .comparing(Milestone::getDueDate)
                        .thenComparing(Milestone::getName))
                .collect(Collectors.toList());
    }
}
