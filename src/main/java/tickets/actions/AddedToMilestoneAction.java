package tickets.actions;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;

@Getter
@JsonPropertyOrder({"milestone", "by", "timestamp", "action"})
public final class AddedToMilestoneAction extends Action {
    private String milestone;

    public AddedToMilestoneAction(final String by,
                                  final String timestamp, final String milestone) {
        super("ADDED_TO_MILESTONE", by, timestamp);
        this.milestone = milestone;
    }
}
