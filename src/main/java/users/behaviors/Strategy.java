package users.behaviors;

import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;

import java.util.List;

public interface Strategy {
    /**
     * Get the tickets that a user can see.
     * User existence should be validated externally.
     * @param sim
     * @param input
     * @return the tickets
     */
    List<Ticket> getVisibleTickets(TicketTrackingSim sim, CommandInput input);
}
