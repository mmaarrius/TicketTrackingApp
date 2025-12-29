package users;

import simulation.Milestone;
import tickets.actions.Action;
import users.behaviors.Strategy;
import fileio.CommandInput;
import lombok.Getter;
import simulation.TicketTrackingSim;
import tickets.Ticket;

import java.util.List;
import java.util.Map;

@Getter
public abstract class User {
    protected String username;
    protected String email;
    protected Role role;
    protected Strategy userStrategy;

    public User(final String username, final String email, final Role role) {
        this.username = username;
        this.email = email;
        this.role = role;
    }

    /**
     * Every user can view specific tickets.
     * @param simulation
     * @param input
     * @return the tickets
     */
    public List<Ticket> viewTickets(final TicketTrackingSim simulation, final CommandInput input) {
        return userStrategy.getVisibleTickets(simulation, input);
    }

    /**
     * Every user can view specific milestones.
     * @param simulation
     * @return the tickets
     */
    public List<Milestone> viewMilestones(final TicketTrackingSim simulation) {
        return userStrategy.getVisibleMilestones(simulation, this);
    }

    /**
     * See the history of every allowed ticket.
     * @param sim
     * @return
     */
    public Map<Ticket, List<Action>> getVisibleHistories(final TicketTrackingSim sim) {
        return userStrategy.viewTicketHistory(sim, this);
    }
}
