package commands;

import factories.TicketFactory;
import users.Reporter;
import users.Role;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.InvalidUserValidation;
import commands.validators.UserRoleValidation;
import commands.validators.TestingPhaseValidator;
import commands.validators.AnonymousReportValidation;
import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.attributes.BusinessPriority;

public final class ReportTicketCmd extends Command {

    public ReportTicketCmd(final ObjectMapper mapper) {
        super(mapper);
    }

    @Override
    protected void setAllowedUsers() {
        allowedUsers.add(Role.REPORTER);
    }

    @Override
    protected void setValidationChain() {
        validationChain = new InvalidUserValidation();
        validationChain.setNextValidator(new UserRoleValidation(allowedUsers))
                .setNextValidator(new TestingPhaseValidator())
                .setNextValidator(new AnonymousReportValidation());
    }

    @Override
    public ObjectNode execute(final TicketTrackingSim simulation, final CommandInput input) {
        // Check
        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            return createOutputWithDefaultDetails(input)
                    .put("error", validationError);
        }

        /* Report ticket */
        TicketFactory factory = simulation.getTicketFactory();
        Ticket ticket = factory.create(input);

        // Anonymous tickets have low priority
        if (ticket.getReportedBy() == null || ticket.getReportedBy().isEmpty()) {
            ticket.setBusinessPriority(BusinessPriority.LOW);
        }
        simulation.addTicket(ticket);

        // Add ticket to reporter's list (only for non-anonymous tickets)
        if (ticket.getReportedBy() != null && !ticket.getReportedBy().isEmpty()) {
            Reporter reporter = (Reporter) simulation.findUserByName(input.getUsername());
            if (reporter != null) {
                reporter.addToReportedTickets(ticket.getId());
            }
        }

        // No output for this command
        return null;
    }
}
