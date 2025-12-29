package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.MustBeInProgressValidation;
import commands.validators.InvalidUserValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.actions.DeassignedAction;
import users.Developer;
import users.Role;

public final class UndoAssignTicketCmd extends Command {
    public UndoAssignTicketCmd(final ObjectMapper mapper) {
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
                .setNextValidator(new MustBeInProgressValidation());
    }

    @Override
    public ObjectNode execute(final TicketTrackingSim simulation, final CommandInput input) {
        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            return createOutputWithDefaultDetails(input)
                    .put("error", validationError);
        }

        Ticket ticket = simulation.findTicketById(input.getTicketID());
        Developer dev = (Developer) simulation.findUserByName(input.getUsername());
        if (dev == null || ticket == null) {
            return null;
        }

        dev.unassignTicket(ticket);
        ticket.addAction(new DeassignedAction(input.getUsername(), input.getTimestamp()));

        // TODO: add to history

        // No output
        return null;
    }
}
