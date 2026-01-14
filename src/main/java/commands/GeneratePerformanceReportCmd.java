package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.InvalidUserValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import reports.PerformanceReport;
import simulation.TicketTrackingSim;
import users.Role;

public final class GeneratePerformanceReportCmd extends Command {
    public GeneratePerformanceReportCmd(final ObjectMapper mapper) {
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

        PerformanceReport report = new PerformanceReport(simulation,
                input.getUsername(), input.getTimestamp());

        ArrayNode reportArray = finalOutput.putArray("report");

        for (ObjectNode devNode : report.getReportData()) {
            reportArray.add(devNode);
        }

        return finalOutput;
    }
}
