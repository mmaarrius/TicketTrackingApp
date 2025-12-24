package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;

public final class Least10CharactersValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        if (input.getComment().length() < 10) {
            return "Comment must be at least 10 characters long.";
        }
        return validateNext(simulation, input);
    }
}
