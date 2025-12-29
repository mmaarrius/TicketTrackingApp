package tickets;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Getter;
import lombok.Setter;
import simulation.Milestone;
import tickets.actions.Action;
import tickets.attributes.BusinessPriority;
import tickets.attributes.ExpertiseArea;
import tickets.attributes.Status;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Iterator;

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
    protected Deque<Comment> commentsStack = new LinkedList<>();
    protected Milestone parentMilestone;
    protected List<Action> history = new ArrayList<>();

    @Getter
    @JsonPropertyOrder({"author", "content", "createdAt"})
    public class Comment {
        private final String author;
        private final String content;
        private final String createdAt;

        public Comment(final String author, final String content, final String createdAt) {
            this.author = author;
            this.content = content;
            this.createdAt = createdAt;
        }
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
     * Increase the status of the ticket by one level,
     * up to closed status.
     * */
    public void increaseStatus() {
        switch (status) {
            case OPEN -> status = Status.IN_PROGRESS;
            case IN_PROGRESS -> status = Status.RESOLVED;
            case RESOLVED -> status = Status.CLOSED;
            default -> {

            }
        }
    }

    /**
     * Decrease the status of the ticket by
     * one level, down to OPEN status.
     */
    public void decreaseStatus() {
        switch (status) {
            case CLOSED -> status = Status.RESOLVED;
            case RESOLVED -> status = Status.IN_PROGRESS;
            case IN_PROGRESS -> status = Status.OPEN;
            default -> {

            }
        }
    }

    /**
     * Transform a comment object to json format.
     * @return
     */
    public ArrayNode commentsToJSON() {
        return new ObjectMapper().valueToTree(this.commentsStack);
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

    /**
     * Add a comment to the stack of comments.
     * @param comment
     */
    public void addComment(final Comment comment) {
        commentsStack.push(comment);
    }

    /**
     * Remove the last comment created by the user.
     * @param username
     */
    public void removeLastCommentOfUser(final String username) {
        Iterator<Comment> it = commentsStack.iterator();
        Comment target = null;

        while (it.hasNext()) {
            Comment c = it.next();
            if (c.author.equals(username)) {
                target = c;
                break;
            }
        }

        if (target != null) {
            commentsStack.remove(target);
        }
    }

    /**
     * Add an action performed on the ticket
     * in its history.
     * @param action
     */
    public void addAction(final Action action) {
        history.add(action);
    }
}


