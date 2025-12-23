package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.attributes.Status;

public final class InProgressTicketValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        Ticket ticket = simulation.findTicketById(input.getTicketID());
        if (ticket == null) {
            return "Ticket not found.";
        }

        if (ticket.getStatus() != Status.IN_PROGRESS) {
            return "Only IN_PROGRESS tickets can be unassigned.";
        }

        return validateNext(simulation, input);
    }
}
