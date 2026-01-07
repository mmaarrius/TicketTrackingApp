package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.InvalidUserValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import reports.ResolutionEfficiencyReport;
import simulation.TicketTrackingSim;
import users.Role;

public final class GenerateResolutionEfficiencyReportCmd extends Command {
    public GenerateResolutionEfficiencyReportCmd(final ObjectMapper mapper) {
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
        ObjectNode finalOutput = createOutputWithDefaultDetails(input);
        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            return finalOutput.put("error", validationError);
        }


        return finalOutput.set("report",
                new ResolutionEfficiencyReport(simulation).toJSON(mapper));
    }
}
