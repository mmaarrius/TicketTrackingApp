package factories;

import users.User;
import users.Manager;
import users.Developer;
import users.Reporter;
import users.Role;
import users.Seniority;
import fileio.UserInput;
import tickets.attributes.ExpertiseArea;

public final class UserFactory implements Factory<UserInput, User> {
    @Override
    public User create(final UserInput input) {
        return switch (input.getRole()) {
            case "REPORTER" ->
                new Reporter(input.getUsername(),
                        input.getEmail(),
                        Role.createRole(input.getRole()));
            case "DEVELOPER" ->
                new Developer(input.getUsername(),
                        input.getEmail(),
                        Role.createRole(input.getRole()),
                        input.getHireDate(),
                        ExpertiseArea.createArea(input.getExpertiseArea()),
                        Seniority.createSeniority(input.getSeniority()));
            case "MANAGER" ->
                new Manager(input.getUsername(),
                        input.getEmail(),
                        Role.createRole(input.getRole()),
                        input.getHireDate(),
                        input.getSubordinates());
            default -> throw new IllegalArgumentException("Invalid argument " + input.getRole());
        };
    }
}
