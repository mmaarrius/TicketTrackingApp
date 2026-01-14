package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;

public final class Least10CharactersValidation extends CommandValidator {
    public final static int NR_CHARACTERS = 10;
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        if (input.getComment().length() < NR_CHARACTERS) {
            return "Comment must be at least " + NR_CHARACTERS + " characters long.";
        }
        return validateNext(simulation, input);
    }
}
