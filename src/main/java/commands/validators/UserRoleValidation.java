package commands.validators;

import users.Role;
import fileio.CommandInput;
import simulation.TicketTrackingSim;

import java.util.List;

public final class UserRoleValidation extends CommandValidator {
    private List<Role> allowedUsers;

    public UserRoleValidation(final List<Role> allowedUsers) {
        this.allowedUsers = allowedUsers;
    }

    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        Role userRole = simulation.findUserByName(input.getUsername()).getRole();

        if (!allowedUsers.contains(userRole)) {
            StringBuilder sb = new StringBuilder();
            sb.append("The user does not have permission to execute this command: required role ");

            for (int i = 0; i < allowedUsers.size(); i++) {
                sb.append(allowedUsers.get(i));
                if (i < allowedUsers.size() - 1) {
                    sb.append(", ");
                }
            }

            sb.append("; user role ").append(userRole).append(".");
            return sb.toString();
        }

        return validateNext(simulation, input);
    }
}
