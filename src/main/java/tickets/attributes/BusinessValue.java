package tickets.attributes;

public enum BusinessValue {
    S,
    M,
    L,
    XL;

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
