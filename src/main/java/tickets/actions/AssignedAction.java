package tickets.actions;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;

@Getter
@JsonPropertyOrder({"by", "timestamp", "action"})
public final class AssignedAction extends Action {

    public AssignedAction(final String by, final String timestamp) {
        super("ASSIGNED", by, timestamp);
    }
}
