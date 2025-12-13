package users;

public enum Role {
    REPORTER,
    DEVELOPER,
    MANAGER;

    /**
     * Return a role value based on the specified type string.
     * @param type
     * @return role value
     */
    public static Role createRole(final String type) {
        try {
            return Role.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return REPORTER;
        }
    }
}
