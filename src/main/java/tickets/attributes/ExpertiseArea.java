package tickets.attributes;

public enum ExpertiseArea {
    FRONTEND,
    BACKEND,
    DEVOPS,
    DESIGN,
    DB,
    FULLSTACK;

    /**
     * Get a new value of expertise area based on the type string.
     * @param type
     * @return ExpertiseArea value
     */
    public static ExpertiseArea createArea(final String type) {
        try {
            return ExpertiseArea.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return ExpertiseArea.FRONTEND;
        }
    }
}
