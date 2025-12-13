package tickets.attributes;

public enum Status {
    OPEN,
    IN_PROGRESS,
    RESOLVED,
    CLOSED;

    /**
     * Get a new status value based on the specified type string.
     * @param type
     * @return status value
     */
    public static Status createStatus(final String type) {
        try {
            return Status.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return OPEN;
        }
    }
}
