package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import users.Role;
import users.User;

public final class CommNotReportedByRepValidation extends CommandValidator {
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
        if (user.getRole() != Role.REPORTER) {
            return validateNext(simulation, input);
        }

        if (!ticket.getReportedBy().equals(input.getUsername())) {
            return "Reporter " + user.getUsername()
                    + " cannot comment on ticket "
                    + ticket.getId() + ".";
        }
        return validateNext(simulation, input);
    }
}
