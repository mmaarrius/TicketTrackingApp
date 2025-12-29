package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.ChangeStatusToNotAssignedTckValidation;
import commands.validators.InvalidUserValidation;
import commands.validators.MustNotToBeInProgressValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.actions.StatusChangedAction;
import tickets.attributes.Status;
import users.Role;

public final class UndoChangeStatusCmd extends Command {
    public UndoChangeStatusCmd(final ObjectMapper mapper) {
        super(mapper);
    }

    @Override
    protected void setAllowedUsers() {
        allowedUsers.add(Role.DEVELOPER);
        allowedUsers.add(Role.MANAGER);
    }

    @Override
    protected void setValidationChain() {
        validationChain = new InvalidUserValidation();
        validationChain.setNextValidator(new UserRoleValidation(allowedUsers))
                .setNextValidator(new ChangeStatusToNotAssignedTckValidation())
                .setNextValidator(new MustNotToBeInProgressValidation());
    }

    @Override
    public ObjectNode execute(final TicketTrackingSim simulation,
                              final CommandInput input) {
        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            if (validationError.equals("To IN_PROGRESS tickets can't undo status.")) {
                return null;
            }
            return createOutputWithDefaultDetails(input)
                    .put("error", validationError);
        }

        Ticket ticket = simulation.findTicketById(input.getTicketID());
        Status initial = ticket.getStatus();
        ticket.decreaseStatus();

        ticket.addAction(new StatusChangedAction(input.getUsername(),
                input.getTimestamp(), initial.toString(),
                ticket.getStatus().toString()));

        return null;
    }
}
