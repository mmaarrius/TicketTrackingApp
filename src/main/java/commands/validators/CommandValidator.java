package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;

public abstract class CommandValidator {
    protected CommandValidator nextValidator;

    /**
     * Set the next validation rule in the chain.
     * @param next
     * @return
     */
    public CommandValidator setNextValidator(final CommandValidator next) {
        this.nextValidator = next;
        return nextValidator;
    }

    /**
     * Perform the validation rule and return the error
     * if it's necessary.
     * @param simulation
     * @param input
     * @return
     */
    public abstract String validate(TicketTrackingSim simulation, CommandInput input);

    /**
     * Move to the validation of the next validator.
     * @param simulation
     * @param input
     * @return
     */
    protected String validateNext(final TicketTrackingSim simulation, final CommandInput input) {
        if (nextValidator == null) {
            return null;
        } else {
            return nextValidator.validate(simulation, input);
        }
    }
}
