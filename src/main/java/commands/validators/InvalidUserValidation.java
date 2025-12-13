package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;

public final class InvalidUserValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        if (simulation.findUserByName(input.getUsername()) == null) {
            return "The user " + input.getUsername() + " does not exist.";
        }
        return validateNext(simulation, input);
    }
}
