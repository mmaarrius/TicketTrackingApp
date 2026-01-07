package tickets.attributes;

import lombok.Getter;

public enum Severity {
    MINOR(1),
    MODERATE(2),
    SEVERE(3);

    @Getter
    private final int value;

    Severity(final int value) {
        this.value = value;
    }
    /**
     * Get a new severity value based on specified string type.
     * @param type
     * @return severity value
     */
    public static Severity createSeverity(final String type) {
        try {
            return Severity.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return MINOR;
        }
    }
}
