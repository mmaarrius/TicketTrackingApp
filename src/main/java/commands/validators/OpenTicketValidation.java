package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.attributes.Status;

public final class OpenTicketValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        Ticket ticket = simulation.findTicketById(input.getTicketID());
        if (ticket == null) {
            return "Ticket not found";
        }

        if (ticket.getStatus() != Status.OPEN) {
            return "Only OPEN tickets can be assigned.";
        }

        return validateNext(simulation, input);
    }
}
