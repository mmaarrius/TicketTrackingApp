package tickets.attributes;

import lombok.Getter;

public enum BusinessPriority {
    LOW(1),
    MEDIUM(2),
    HIGH(3),
    CRITICAL(4);

    @Getter
    private final int value;

    BusinessPriority(final int value) {
        this.value = value;
    }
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
