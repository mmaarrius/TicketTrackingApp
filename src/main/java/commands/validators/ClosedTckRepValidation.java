package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.attributes.Status;
import users.Role;
import users.User;

public final class ClosedTckRepValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        Ticket ticket = simulation.findTicketById(input.getTicketID());
        if (ticket == null) {
            return "Ticket not found.";
        }
        User user = simulation.findUserByName(input.getUsername());
        if (user == null) {
            return "User not found.";
        }

        if (user.getRole() == Role.REPORTER && ticket.getStatus() == Status.CLOSED) {
            return "Reporters cannot comment on CLOSED tickets.";
        }

        return validateNext(simulation, input);

    }
}
