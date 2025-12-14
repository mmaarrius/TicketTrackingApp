package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.InvalidUserValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import simulation.Milestone;
import simulation.TicketTrackingSim;
import users.Role;
import users.User;

import java.util.List;

public final class ViewMilestonesCmd extends Command {
    public ViewMilestonesCmd(final ObjectMapper mapper) {
        super(mapper);
    }

    @Override
    protected void setAllowedUsers() {
        allowedUsers.add(Role.MANAGER);
        allowedUsers.add(Role.DEVELOPER);
    }

    @Override
    protected void setValidationChain() {
        validationChain = new InvalidUserValidation();
        validationChain.setNextValidator(new UserRoleValidation(allowedUsers));
    }

    @Override
    public ObjectNode execute(final TicketTrackingSim simulation, final CommandInput input) {
        ObjectNode finalOutput = createOutputWithDefaultDetails(input);
        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            return finalOutput.put("error", validationError);
        }

        User user = simulation.findUserByName(input.getUsername());

        List<Milestone> milestones = user.viewMilestones(simulation);
        ArrayNode listOfMilestones = mapper.createArrayNode();
        for (Milestone mst : milestones) {
            listOfMilestones.add(mst.toJson());
        }

        finalOutput.put("milestones", listOfMilestones);
        return finalOutput;
    }
}
