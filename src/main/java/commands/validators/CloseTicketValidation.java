package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.attributes.Status;

public final class CloseTicketValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation,
                           final CommandInput input) {
        Ticket ticket = simulation.findTicketById(input.getTicketID());
        if (ticket.getStatus() == Status.CLOSED) {
            return "Ticket is closed.";
        }

        return validateNext(simulation, input);
    }
}
