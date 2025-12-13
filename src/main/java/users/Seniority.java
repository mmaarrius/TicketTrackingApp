package users;

public enum Seniority {
    JUNIOR,
    MID,
    SENIOR;

    /**
     * Returns a seniority value based on the specified type string.
     * @param type
     * @return seniority value
     */
    public static Seniority createSeniority(final String type) {
        try {
            return Seniority.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return JUNIOR;
        }
    }
}
