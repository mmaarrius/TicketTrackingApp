package tickets;

import lombok.Getter;
import lombok.Setter;
import tickets.attributes.BusinessPriority;
import tickets.attributes.ExpertiseArea;
import tickets.attributes.Status;

@Getter
@Setter
abstract class Ticket {
    protected int id;
    protected String type;
    protected String title;
    protected BusinessPriority businessPriority;
    protected Status status;
    protected ExpertiseArea expertiseArea;
    protected String reportedBy;

    /* optional */
    protected String description;
}
