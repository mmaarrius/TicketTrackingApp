package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.ExpertiseCompatibilityValidation;
import commands.validators.InvalidUserValidation;
import commands.validators.SeniorityCompatibilityValidation;
import commands.validators.UserRoleValidation;
import commands.validators.OpenTicketValidation;
import commands.validators.DevInMilestoneValidation;
import commands.validators.BlockedMilestoneValidation;
import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.actions.AssignedAction;
import tickets.actions.StatusChangedAction;
import tickets.attributes.Status;
import users.Developer;
import users.Role;

import java.time.LocalDate;

public final class AssignTicketCmd extends Command {


    public AssignTicketCmd(final ObjectMapper mapper) {
        super(mapper);
    }

    @Override
    protected void setAllowedUsers() {
        allowedUsers.add(Role.DEVELOPER);
    }

    @Override
    protected void setValidationChain() {
        validationChain = new InvalidUserValidation();
        validationChain.setNextValidator(new UserRoleValidation(allowedUsers))
                .setNextValidator(new ExpertiseCompatibilityValidation())
                .setNextValidator(new SeniorityCompatibilityValidation())
                .setNextValidator(new OpenTicketValidation())
                .setNextValidator(new DevInMilestoneValidation())
                .setNextValidator(new BlockedMilestoneValidation());
    }

    @Override
    public ObjectNode execute(final TicketTrackingSim simulation, final CommandInput input) {
        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            return createOutputWithDefaultDetails(input)
                    .put("error", validationError);
        }

        Developer dev = (Developer) simulation.findUserByName(input.getUsername());
        Ticket ticket = simulation.findTicketById(input.getTicketID());

        // Change the assigning values of the ticket
        ticket.setAssignedAt(LocalDate.parse(input.getTimestamp()));
        ticket.setAssignedTo(input.getUsername());

        // Add the ticket to the developer tickets
        dev.addToAssignTickets(ticket);


        // Add to history
        ticket.addAction(new AssignedAction(input.getUsername(), input.getTimestamp()));
        ticket.addAction(new StatusChangedAction(input.getUsername(),
                input.getTimestamp(), Status.OPEN.toString(), Status.IN_PROGRESS.toString()));

        return null;
    }
}
