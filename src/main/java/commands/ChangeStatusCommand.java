package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.ChangeStatusToNotAssignedTckValidation;
import commands.validators.CloseTicketValidation;
import commands.validators.InvalidUserValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import simulation.Milestone;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.actions.StatusChangedAction;
import tickets.attributes.Status;
import users.Role;

import java.time.LocalDate;

public final class ChangeStatusCommand extends Command {
    public ChangeStatusCommand(final ObjectMapper mapper) {
        super(mapper);
    }

    @Override
    protected void setAllowedUsers() {
        allowedUsers.add(Role.DEVELOPER);
    }

    @Override
    protected void setValidationChain() {
        validationChain = new InvalidUserValidation();
        validationChain.setNextValidator(new UserRoleValidation(allowedUsers))
                .setNextValidator(new ChangeStatusToNotAssignedTckValidation())
                .setNextValidator(new CloseTicketValidation());
    }

    @Override
    public ObjectNode execute(final TicketTrackingSim simulation, final CommandInput input) {
        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            if (validationError.equals("Ticket not found.")) {
                return null;
            }
            return createOutputWithDefaultDetails(input)
                    .put("error", validationError);
        }

        Ticket ticket = simulation.findTicketById(input.getTicketID());
        Status initial = ticket.getStatus();
        ticket.increaseStatus();

        // Set end date if the ticket was resolved
        if (ticket.getStatus().equals(Status.CLOSED)
        || ticket.getStatus().equals(Status.RESOLVED)) {
            ticket.setSolvedAt(LocalDate.parse(input.getTimestamp()));
        }

        // Add command to history
        ticket.addAction(new StatusChangedAction(input.getUsername(),
                input.getTimestamp(),
                initial.toString(),
                ticket.getStatus().toString()));

        // Close the milestone if this was the last ticket
        Milestone milestone = ticket.getParentMilestone();
        if (!milestone.hasTicketsForWork()) {
            simulation.closeMilestone(milestone, input);
        }

        return null;
    }
}
