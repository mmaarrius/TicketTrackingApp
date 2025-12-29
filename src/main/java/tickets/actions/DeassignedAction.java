package tickets.actions;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;

@Getter
@JsonPropertyOrder({"action", "by", "timestamp"})
public final class DeassignedAction extends Action {

    public DeassignedAction(final String by, final String timestamp) {
        super("DE-ASSIGNED", by, timestamp);
    }
}
