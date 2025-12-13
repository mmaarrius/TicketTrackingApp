package tickets.attributes;

public enum Severity {
    MINOR,
    MODERATE,
    SEVERE;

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
