package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;

public final class TicketAlreadyInMilestoneValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        for (Integer ticketId : input.getTickets()) {
            Ticket ticket = simulation.findTicketById(ticketId);
            if (ticket != null && ticket.getParentMilestone() != null) {
                return "Tickets "
                        + ticket.getId()
                        + " already assigned to milestone "
                        + ticket.getParentMilestone().getName()
                        + ".";
            }
        }

        return validateNext(simulation, input);
    }
}
