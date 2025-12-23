package tickets;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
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

    /**
     * Increase the priority to the next level.
     * LOW -> MEDIUM -> HIGH -> CRITICAL
     */
    public void increasePriority() {
        switch (businessPriority) {
            case LOW -> businessPriority = BusinessPriority.MEDIUM;
            case MEDIUM -> businessPriority = BusinessPriority.HIGH;
            case HIGH -> businessPriority = BusinessPriority.CRITICAL;
            default -> {

            }
        }
    }

    /**
     * Transform a comment object to json format.
     * @return
     */
    public ArrayNode commentsToJSON() {
        ObjectMapper mapper = new ObjectMapper();
        ArrayNode commentsOutputArray = mapper.createArrayNode();

        comments.forEach(comment -> {
            ObjectNode cmtOutput = mapper.createObjectNode();
            cmtOutput.put("author", comment.author)
                    .put("content", comment.content)
                    .put("createdAt", comment.createdAt);

            commentsOutputArray.add(cmtOutput);
        });

        return commentsOutputArray;
    }

    /**
     * Transform a ticket to json format.
     * @return
     */
    public ObjectNode toJSON() {
        return new ObjectMapper().createObjectNode()
                .put("id", id)
                .put("type", type)
                .put("title", title)
                .put("businessPriority", businessPriority.toString())
                .put("status", status.toString())
                .put("createdAt", createdAt.toString())
                .put("assignedAt",
                        assignedAt != null ? assignedAt.toString() : "")
                .put("solvedAt",
                        solvedAt != null ? solvedAt.toString() : "")
                .put("assignedTo",
                        assignedTo != null ? assignedTo : "")
                .put("reportedBy",
                        reportedBy != null ? reportedBy : "")
                .set("comments", commentsToJSON());
    }
}


