package commands.validators;

import fileio.CommandInput;
import simulation.Milestone;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import users.Developer;

public final class DevInMilestoneValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        Developer developer = (Developer) simulation.findUserByName(input.getUsername());
        Ticket ticket = simulation.findTicketById(input.getTicketID());
        Milestone mst = ticket.getParentMilestone();

        if (mst != null && !mst.getAssignedDevs().contains(developer.getUsername())) {
            return "Developer " + developer.getUsername() + " is not assigned to milestone "
                    + mst.getName() + ".";
        }
        return validateNext(simulation, input);
    }
}
