package users;

import tickets.attributes.BusinessPriority;

import java.util.List;

public record SeniorityAccess(
        List<String> allowedTypes,
        List<BusinessPriority> allowedPriorities
) {

    /**
     * Check if the user can assign a ticket by
     * seniority level.
     * @param type
     * @param priority
     * @return true/false
     */
    public boolean canAccess(final String type, final BusinessPriority priority) {
        return allowedTypes.contains(type) && allowedPriorities.contains(priority);
    }
}
