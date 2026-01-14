package users;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import tickets.Ticket;
import tickets.attributes.ExpertiseArea;
import tickets.attributes.Status;
import users.behaviors.DeveloperStrategy;

import java.util.ArrayList;
import java.util.List;

@JsonPropertyOrder({"username", "expertiseArea", "seniority", "performanceScore", "hireDate"})
@JsonIgnoreProperties({"assignedTickets", "userStrategy", "role", "email", "notifications"})
@Getter
public final class Developer extends User {
    private final String hireDate;
    private final ExpertiseArea expertiseArea;
    private final Seniority seniority;
    private final List<Ticket> assignedTickets = new ArrayList<>();

    public Developer(final String username, final String email, final Role role,
                     final String hireDate, final ExpertiseArea expertiseArea,
                     final Seniority seniority) {
        super(username, email, role);
        this.hireDate = hireDate;
        this.expertiseArea = expertiseArea;
        this.seniority = seniority;
        userStrategy = new DeveloperStrategy();
    }

    /**
     * The dev will work on this ticket. Add to
     * the tickets the dev is also working to.
     * @param ticket
     */
    public void addToAssignTickets(final Ticket ticket) {
        ticket.setStatus(Status.IN_PROGRESS);
        assignedTickets.add(ticket);
    }

    /**
     * Remove the ticket from the assigned tickets of
     * the developer. Modify certain fields of the ticket
     * because of changing its state.
     * @param ticket
     */
    public void unassignTicket(final Ticket ticket) {
        ticket.setStatus(Status.OPEN);
        ticket.setAssignedTo(null);
        ticket.setAssignedAt(null);
        assignedTickets.remove(ticket);
    }
}
