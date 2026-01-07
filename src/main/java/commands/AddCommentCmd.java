package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.ClosedTckRepValidation;
import commands.validators.CommentOnAnonymousTckValidation;
import commands.validators.InvalidUserValidation;
import commands.validators.TicketExistsValidation;
import commands.validators.UserRoleValidation;
import commands.validators.Least10CharactersValidation;
import commands.validators.CommNotAssignedTckByDevValidation;
import commands.validators.CommNotReportedByRepValidation;
import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import users.Role;

public final class AddCommentCmd extends Command {

    public AddCommentCmd(final ObjectMapper mapper) {
        super(mapper);
    }

    @Override
    protected void setAllowedUsers() {
        allowedUsers.add(Role.DEVELOPER);
        allowedUsers.add(Role.REPORTER);
    }

    @Override
    protected void setValidationChain() {
        validationChain = new InvalidUserValidation();
        validationChain.setNextValidator(new UserRoleValidation(allowedUsers))
                .setNextValidator(new TicketExistsValidation())
                .setNextValidator(new CommentOnAnonymousTckValidation())
                .setNextValidator(new ClosedTckRepValidation())
                .setNextValidator(new Least10CharactersValidation())
                .setNextValidator(new CommNotAssignedTckByDevValidation())
                .setNextValidator(new CommNotReportedByRepValidation());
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

        Ticket.Comment comment = ticket.new Comment(input.getUsername(),
                input.getComment(), input.getTimestamp());
        ticket.addComment(comment);

        return null;
    }
}
