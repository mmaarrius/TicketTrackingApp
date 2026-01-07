package tickets.attributes;

import lombok.Getter;

public enum Frequency {
    RARE(1),
    OCCASIONAL(2),
    FREQUENT(3),
    ALWAYS(4);

    @Getter
    private final int value;

    Frequency(final int value) {
        this.value = value;
    }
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
