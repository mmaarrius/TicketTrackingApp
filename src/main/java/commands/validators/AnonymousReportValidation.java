package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;

public final class AnonymousReportValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        String reportedBy = input.getParams().getReportedBy();
        if ((reportedBy == null
                || reportedBy.isEmpty())
                && !input.getParams().getType().equals("BUG")) {
            return "Anonymous reports are only allowed for tickets of type BUG.";
        }
        return validateNext(simulation, input);
    }
}
