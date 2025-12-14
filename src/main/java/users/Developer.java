package users;

import tickets.attributes.ExpertiseArea;
import users.behaviors.DeveloperStrategy;

public final class Developer extends User {
    private final String hireDate;
    private final ExpertiseArea expertiseArea;
    private Seniority seniority;

    public Developer(final String username, final String email, final Role role,
                     final String hireDate, final ExpertiseArea expertiseArea,
                     final Seniority seniority) {
        super(username, email, role);
        this.hireDate = hireDate;
        this.expertiseArea = expertiseArea;
        this.seniority = seniority;
        userStrategy = new DeveloperStrategy();
    }
}
