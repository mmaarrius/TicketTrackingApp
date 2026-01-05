package users.behaviors;

import simulation.Milestone;
import tickets.actions.Action;
import users.Developer;
import users.Reporter;
import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import users.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class ReporterStrategy implements Strategy {
    @Override
    public List<Ticket> getVisibleTickets(final TicketTrackingSim sim, final CommandInput input) {
        Reporter reporter = (Reporter) sim.findUserByName(input.getUsername());
        if (reporter == null) {
            return null;
        }

        List<Integer> reporterTickets = reporter.getReportedTickets();
        if (reporterTickets == null) {
            return null;
        }

        List<Ticket> viewTickets = new ArrayList<>();
        for (int ticketId : reporterTickets) {
            Ticket ticket = sim.findTicketById(ticketId);
            if (ticket != null
                    && ticket.getReportedBy() != null
                    && !ticket.getReportedBy().isEmpty()) {
                viewTickets.add(ticket);
            }
        }

        return viewTickets;
    }

    @Override
    public List<Developer> getVisibleDevs(final TicketTrackingSim sim,
                                          final CommandInput input) {
        return List.of();
    }

    @Override
    public List<Milestone> getVisibleMilestones(final TicketTrackingSim sim, final User user) {
        return List.of();
    }

    @Override
    public Map<Ticket, List<Action>> viewTicketHistory(final TicketTrackingSim sim,
                                                       final User user) {
        return Map.of();
    }
}
