package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.InvalidUserValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import simulation.TicketTrackingSim;
import users.Role;
import users.User;

import java.util.ArrayList;
import java.util.List;

public final class ViewNotifications extends Command {
    public ViewNotifications(final ObjectMapper mapper) {
        super(mapper);
    }

    @Override
    protected void setAllowedUsers() {
        allowedUsers.add(Role.DEVELOPER);
    }

    @Override
    protected void setValidationChain() {
        validationChain = new InvalidUserValidation();
        validationChain.setNextValidator(new UserRoleValidation(allowedUsers));
    }

    @Override
    public ObjectNode execute(final TicketTrackingSim simulation,
                              final CommandInput input) {
        ObjectNode finalOutput = createOutputWithDefaultDetails(input);

        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            return finalOutput.put("error", validationError);
        }

        User user = simulation.findUserByName(input.getUsername());

        List<String> notificationsCopy = new ArrayList<>(user.getNotifications());
        finalOutput.putPOJO("notifications", notificationsCopy);

        // Notifications are removed after viewing
        user.clearNotifications();

        return finalOutput;
    }
}
