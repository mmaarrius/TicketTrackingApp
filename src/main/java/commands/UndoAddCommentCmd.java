package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.CommentOnAnonymousTckValidation;
import commands.validators.InvalidUserValidation;
import commands.validators.TicketExistsValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import users.Role;

public final class UndoAddCommentCmd extends Command {

    public UndoAddCommentCmd(final ObjectMapper mapper) {
        super(mapper);
    }

    @Override
    protected void setAllowedUsers() {
        allowedUsers.add(Role.REPORTER);
        allowedUsers.add(Role.DEVELOPER);
    }

    @Override
    protected void setValidationChain() {
        validationChain = new InvalidUserValidation();
        validationChain.setNextValidator(new UserRoleValidation(allowedUsers))
                .setNextValidator(new TicketExistsValidation())
                .setNextValidator(new CommentOnAnonymousTckValidation());
    }

    @Override
    public ObjectNode execute(final TicketTrackingSim simulation,
                              final CommandInput input) {
        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            if (validationError.equals("Ticket not found.")) {
                return null;
            }
            return createOutputWithDefaultDetails(input)
                    .put("error", validationError);
        }

        Ticket ticket = simulation.findTicketById(input.getTicketID());
        ticket.removeLastCommentOfUser(input.getUsername());
        return null;
    }
}
