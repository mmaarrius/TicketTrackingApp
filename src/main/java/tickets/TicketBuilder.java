package tickets;

import tickets.attributes.BusinessPriority;
import tickets.attributes.ExpertiseArea;
import tickets.attributes.Status;

import java.time.LocalDate;

public abstract class TicketBuilder<T extends Ticket, B extends TicketBuilder<T, B>> {
    /* mandatory */
    protected int id;
    protected String type;
    protected String title;
    protected BusinessPriority businessPriority;
    protected Status status;
    protected ExpertiseArea expertiseArea;
    protected String reportedBy;
    protected LocalDate createdAt;

    /* optional fields */
    protected String description = null;

    protected TicketBuilder(final int id, final String type, final String title,
                            final BusinessPriority businessPriority,
                            final ExpertiseArea expertiseArea, final String reportedBy,
                            final LocalDate createdAt) {
        this.id = id;
        this.type = type;
        this.title = title;
        this.businessPriority = businessPriority;
        this.expertiseArea = expertiseArea;
        this.reportedBy = reportedBy;
        this.createdAt = createdAt;
    }

    /**
     * Set the description field.
     * @param desc
     * @return the modified builder
     */
    public B description(final String desc) {
        this.description = desc;
        return (B) this;
    }

    /**
     * Transforms the builder into the ticket.
     * @return the ticket
     */
    public abstract T build();
}
