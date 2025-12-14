package tickets;

import lombok.Getter;
import lombok.Setter;
import simulation.Milestone;
import tickets.attributes.BusinessPriority;
import tickets.attributes.ExpertiseArea;
import tickets.attributes.Status;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public abstract class Ticket {
    protected int id;
    protected String type;
    protected String title;
    protected BusinessPriority businessPriority;
    protected Status status = Status.OPEN;
    protected ExpertiseArea expertiseArea;
    protected LocalDate createdAt;
    protected LocalDate assignedAt;
    protected LocalDate solvedAt;
    protected String assignedTo;
    protected String reportedBy;
    protected List<Comment> comments = new ArrayList<>();
    protected Milestone parentMilestone;

    class Comment {
        private String author;
        private String content;
        private String createdAt;
    }

    /* optional */
    protected String description;

    public void increasePriority() {
        switch (businessPriority) {
            case LOW -> businessPriority = BusinessPriority.MEDIUM;
            case MEDIUM -> businessPriority = BusinessPriority.HIGH;
            case HIGH -> businessPriority = BusinessPriority.CRITICAL;
            default -> {}
        }
    }
}


