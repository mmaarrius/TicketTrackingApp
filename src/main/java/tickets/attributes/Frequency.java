package tickets.attributes;

public enum Frequency {
    RARE,
    OCCASIONAL,
    FREQUENT,
    ALWAYS;

    /**
     * Get a new frequency value based on the specified type string.
     * @param type
     * @return Frequency value
     */
    public static Frequency createFrequency(final String type) {
        try {
            return Frequency.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return Frequency.RARE;
        }
    }
}
