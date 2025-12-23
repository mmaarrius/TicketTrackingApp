package commands.validators;

import fileio.CommandInput;
import simulation.Milestone;
import simulation.TicketTrackingSim;

public final class BlockedMilestoneValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        Milestone mst = simulation.findTicketById(input.getTicketID()).getParentMilestone();

        if (mst != null && mst.isBlocked()) {
            return "Cannot assign ticket " + input.getTicketID() +
                    " from blocked milestone " + mst.getName() + ".";
        }

        return validateNext(simulation, input);
    }
}
