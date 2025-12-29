package tickets.actions;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;

@Getter
@JsonPropertyOrder({"action", "by", "from", "timestamp"})
public class RemovedFromDevAction extends Action {
    private String from;

    public RemovedFromDevAction(final String by,
                                  final String timestamp, final String from) {
        super("REMOVED_FROM_DEV", by, timestamp);
        this.from = from;
    }
}
