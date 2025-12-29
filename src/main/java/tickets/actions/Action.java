package tickets.actions;

import lombok.Getter;

@Getter
public abstract class Action {
    protected String action;
    protected String by;
    protected String timestamp;

    protected Action(final String action, final String by, final String timestamp) {
        this.action = action;
        this.by = by;
        this.timestamp = timestamp;
    }
}
