package users.behaviors;

import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;

import java.util.List;

public final class ManagerStrategy implements Strategy {
    @Override
    public List<Ticket> getVisibleTickets(final TicketTrackingSim sim, final CommandInput input) {
        return sim.getTickets();
    }
}
