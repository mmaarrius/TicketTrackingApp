package users;

import users.behaviors.Strategy;
import fileio.CommandInput;
import lombok.Getter;
import simulation.TicketTrackingSim;
import tickets.Ticket;

import java.util.List;

@Getter
public abstract class User {
    protected String username;
    protected String email;
    protected Role role;
    protected Strategy userStrategy;

    User(final String username, final String email, final Role role) {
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
}
