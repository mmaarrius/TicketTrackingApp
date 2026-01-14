package users;

import lombok.Setter;
import simulation.Milestone;
import simulation.functionalities.notify.Observer;
import tickets.actions.Action;
import users.behaviors.Strategy;
import fileio.CommandInput;
import lombok.Getter;
import simulation.TicketTrackingSim;
import tickets.Ticket;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Getter
public abstract class User implements Observer {
    protected String username;
    protected String email;
    protected Role role;
    protected Strategy userStrategy;
    @Setter
    protected double performanceScore;
    protected List<String> notifications;

    public User(final String username, final String email, final Role role) {
        this.username = username;
        this.email = email;
        this.role = role;
        notifications = new ArrayList<>();
    }

    @Override
    public final void update(final String status) {
        notifications.add(status);
    }

    @Override
    public final void clearNotifications() {
        notifications.clear();
    }

    /**
     * Every user can view specific tickets.
     * @param simulation
     * @param input
     * @return the tickets
     */
    public List<Ticket> getVisibleTickets(final TicketTrackingSim simulation,
                                          final CommandInput input) {
        return userStrategy.getVisibleTickets(simulation, input);
    }

    /**
     * Every user can view specific developers.
     * @param simulation
     * @param input
     * @return
     */
    public List<Developer> getVisibleDevs(final TicketTrackingSim simulation,
                                          final CommandInput input) {
        return userStrategy.getVisibleDevs(simulation, input);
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
