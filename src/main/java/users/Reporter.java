package users;

import users.behaviors.ReporterStrategy;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public final class Reporter extends User {
    private List<Integer> reportedTickets = new ArrayList<>();

    public Reporter(final String username, final String mail, final Role role) {
        super(username, mail, role);
        this.userStrategy = new ReporterStrategy();
    }

    /**
     * Add the ticked id to the Reporter list.
     * @param tickedId
     */
    public void addToReportedTickets(final int tickedId) {
        reportedTickets.add(tickedId);
    }
}
