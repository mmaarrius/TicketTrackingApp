package users.behaviors;

import fileio.CommandInput;
import simulation.Milestone;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.actions.Action;
import users.Developer;
import users.Manager;
import users.Role;
import users.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;


public final class ManagerStrategy implements Strategy {
    @Override
    public List<Ticket> getVisibleTickets(final TicketTrackingSim sim, final CommandInput input) {
        List<Ticket> tickets = sim.getTickets();

        tickets.sort(
                Comparator.comparing(Ticket::getCreatedAt)
                        .thenComparingInt(Ticket::getId)
        );

        return tickets;
    }


    @Override
    public List<Developer> getVisibleDevs(final TicketTrackingSim sim,
                                                final CommandInput input) {
        Manager manager = (Manager) sim.findUserByName(input.getUsername());

        List<Developer> subordinates = new ArrayList<>();

        manager.getSubordinates().forEach(devName -> {
            User user = sim.findUserByName(devName);
            if (user != null && user.getRole() == Role.DEVELOPER) {
                subordinates.add((Developer) user);
            }
        });

        subordinates.sort(
                Comparator.comparing(Developer::getUsername)
        );

        return subordinates;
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
    public Map<Ticket, List<Action>> viewTicketHistory(final TicketTrackingSim sim,
                                                       final User user) {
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
        Map<Ticket, List<Action>> visibleHistories = new LinkedHashMap<>();
        visibleTickets.forEach(ticket -> {
            visibleHistories.put(ticket, ticket.getHistory());
        });

        return visibleHistories;
    }
}
