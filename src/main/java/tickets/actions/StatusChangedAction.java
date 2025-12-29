package tickets.actions;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;

@Getter
@JsonPropertyOrder({"from", "to", "by", "timestamp", "action"})
public class StatusChangedAction extends Action {
    private String from;
    private String to;

    public StatusChangedAction(final String by,
                               final String timestamp, final String from,
                               final String to) {
        super("STATUS_CHANGED", by, timestamp);
        this.from = from;
        this.to = to;
    }
}
