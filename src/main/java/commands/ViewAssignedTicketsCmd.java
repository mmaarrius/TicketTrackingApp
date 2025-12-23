package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.InvalidUserValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import users.Developer;
import users.Role;

import java.util.Comparator;
import java.util.List;

public final class ViewAssignedTicketsCmd extends Command {

    public ViewAssignedTicketsCmd(final ObjectMapper mapper) {
        super(mapper);
    }

    @Override
    protected void setAllowedUsers() {
        allowedUsers.add(Role.DEVELOPER);
    }

    @Override
    protected void setValidationChain() {
        validationChain = new InvalidUserValidation();
        validationChain.setNextValidator(new UserRoleValidation(allowedUsers));
    }

    @Override
    public ObjectNode execute(final TicketTrackingSim simulation, final CommandInput input) {
        // Validate command
        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            return createOutputWithDefaultDetails(input)
                    .put("error", validationError);
        }

        Developer dev = (Developer) simulation.findUserByName(input.getUsername());
        if (dev == null) {
            return null;
        }

        ObjectNode finalOutput = createOutputWithDefaultDetails(input);
        ArrayNode ticketsJSON = mapper.createArrayNode();

        List<Ticket> assignedTickets = dev.getAssignedTickets();
        // Sort the tickets
        assignedTickets.sort(
                Comparator.comparing(Ticket::getBusinessPriority, Comparator.reverseOrder())
                        .thenComparing(Ticket::getCreatedAt)
                        .thenComparingInt(Ticket::getId)
        );

        assignedTickets.forEach(ticket -> {
            ObjectNode ticketJSON = ticket.toJSON();
            // Remove unused fields
            ticketJSON.remove("solvedAt");
            ticketJSON.remove("assignedTo");
            ticketsJSON.add(ticketJSON);
        });

        finalOutput.put("assignedTickets", ticketsJSON);

        return finalOutput;
    }
}
