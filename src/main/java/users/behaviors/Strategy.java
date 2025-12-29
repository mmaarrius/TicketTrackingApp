package users.behaviors;

import fileio.CommandInput;
import simulation.Milestone;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.actions.Action;
import users.User;

import java.util.List;
import java.util.Map;

public interface Strategy {
    /**
     * Get the tickets that a user can see.
     * User existence should be validated externally.
     * @param sim
     * @param input
     * @return the tickets
     */
    List<Ticket> getVisibleTickets(TicketTrackingSim sim, CommandInput input);

    /**
     * Every user can view specific milestones.
     * @param sim
     * @param user
     * @return
     */
    List<Milestone> getVisibleMilestones(TicketTrackingSim sim, User user);

    /**
     * See the history of the tickets allowed,
     * based on the user type.
     * @param sim
     * @param user
     * @return
     */
    Map<Ticket, List<Action>> viewTicketHistory(TicketTrackingSim sim, User user);
}
