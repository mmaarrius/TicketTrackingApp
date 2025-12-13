package tickets.attributes;

public enum BusinessPriority {
    LOW,
    MEDIUM,
    HIGH,
    CRITICAL;

    /**
     * Get the priority based on the string type.
     * @param type
     * @return business priority
     */
    public static BusinessPriority createPriority(final String type) {
        try {
            return BusinessPriority.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return BusinessPriority.LOW;
        }
    }
}
