package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;

public final class TicketExistsValidation extends CommandValidator {

    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        Ticket ticket = simulation.findTicketById(input.getTicketID());
        if (ticket == null) {
            return "Ticket not found.";
        }
        return validateNext(simulation, input);
    }
}
