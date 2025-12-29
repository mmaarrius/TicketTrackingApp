package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.InvalidUserValidation;
import commands.validators.TicketAlreadyInMilestoneValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import simulation.Milestone;
import simulation.TicketTrackingSim;
import tickets.actions.AddedToMilestoneAction;
import users.Role;
import tickets.Ticket;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class CreateMilestoneCmd extends Command {

    public CreateMilestoneCmd(final ObjectMapper mapper) {
        super(mapper);
    }

    @Override
    protected void setAllowedUsers() {
        allowedUsers.add(Role.MANAGER);
    }

    @Override
    protected void setValidationChain() {
        validationChain = new InvalidUserValidation();
        validationChain.setNextValidator(new UserRoleValidation(allowedUsers))
                .setNextValidator(new TicketAlreadyInMilestoneValidation());
    }

    @Override
    public ObjectNode execute(final TicketTrackingSim simulation, final CommandInput input) {
        // Validation
        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            return createOutputWithDefaultDetails(input).put("error", validationError);
        }

        // Get the tickets of milestone
        List<Ticket> tickets = new ArrayList<>();
        for (int ticketId : input.getTickets()) {
            Ticket ticket = simulation.findTicketById(ticketId);
            if (ticket != null) {
                tickets.add(ticket);
                ticket.addAction(new AddedToMilestoneAction(input.getUsername(),
                        input.getTimestamp(), input.getName()));
            }
        }

        Milestone.createMilestone(simulation, input.getName(),
                Arrays.asList(input.getBlockingFor()), input.getTimestamp(),
                input.getDueDate(), tickets, Arrays.asList(input.getAssignedDevs()),
                input.getUsername());

        // No output for this command
        return null;
    }
}
