package commands.validators;

import fileio.CommandInput;
import simulation.Stage;
import simulation.TicketTrackingSim;

public final class TestingPhaseValidator extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        if (simulation.getStage() != Stage.TESTING_STAGE) {
            return "Tickets can only be reported during testing phases.";
        }
        return validateNext(simulation, input);
    }
}
