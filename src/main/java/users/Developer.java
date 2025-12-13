package users;

import tickets.attributes.ExpertiseArea;

public final class Developer extends User {
    private String hireDate;
    private ExpertiseArea expertiseArea;
    private Seniority seniority;

    public Developer(final String username, final String email, final Role role,
                     final String hireDate, final ExpertiseArea expertiseArea,
                     final Seniority seniority) {
        super(username, email, role);
        this.hireDate = hireDate;
        this.expertiseArea = expertiseArea;
        this.seniority = seniority;
    }
}
