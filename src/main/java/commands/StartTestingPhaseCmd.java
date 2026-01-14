package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.InvalidUserValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import simulation.Stage;
import simulation.TicketTrackingSim;
import users.Role;

public final class StartTestingPhaseCmd extends Command {
    public StartTestingPhaseCmd(final ObjectMapper mapper) {
        super(mapper);
    }

    @Override
    protected void setAllowedUsers() {
        allowedUsers.add(Role.MANAGER);
    }

    @Override
    protected void setValidationChain() {
        validationChain = new InvalidUserValidation();
        validationChain.setNextValidator(new UserRoleValidation(allowedUsers));
    }

    @Override
    public ObjectNode execute(final TicketTrackingSim simulation, final CommandInput input) {
        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            return createOutputWithDefaultDetails(input)
                    .put("error", validationError);
        }

        simulation.setStartTime(input.getTimestamp());
        simulation.setStage(Stage.TESTING_STAGE);

        return null;
    }
}
