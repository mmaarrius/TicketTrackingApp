package tickets.attributes;

import lombok.Getter;

public enum BusinessValue {
    S(1),
    M(3),
    L(6),
    XL(10);

    @Getter
    private final int value;

    BusinessValue(final int value) {
        this.value = value;
    }

    /**
     * Get a new business value based on the specified string type.
     * @param type
     * @return BusinessValue
     */
    public static BusinessValue createValue(final String type) {
        try {
            return BusinessValue.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return BusinessValue.S;
        }
    }
}
