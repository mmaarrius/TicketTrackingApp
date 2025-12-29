package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import users.Developer;
import users.Role;
import users.User;

public final class ChangeStatusToNotAssignedTckValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        User user = simulation.findUserByName(input.getUsername());
        if (user == null) {
            return "User not found.";
        }
        if (user.getRole() != Role.DEVELOPER) {
            return validateNext(simulation, input);
        }

        Ticket ticket = simulation.findTicketById(input.getTicketID());
        if (ticket == null) {
            return "Ticket not found.";
        }

        Developer dev = (Developer) user;
        if (!dev.getAssignedTickets().contains(ticket)) {
            return "Ticket " + ticket.getId()
                    + " is not assigned to developer "
                    + dev.getUsername() + ".";
        }

        return validateNext(simulation, input);
    }
}
