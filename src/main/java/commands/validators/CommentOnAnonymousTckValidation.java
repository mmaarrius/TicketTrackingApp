package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;

public final class CommentOnAnonymousTckValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        Ticket ticket = simulation.findTicketById(input.getTicketID());
        if (ticket == null) {
            return "Ticket not found.";
        }

        if (ticket.getReportedBy().isEmpty()) {
            return "Comments are not allowed on anonymous tickets.";
        }

        return validateNext(simulation, input);
    }
}
