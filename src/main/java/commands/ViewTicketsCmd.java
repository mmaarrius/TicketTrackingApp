package commands;

import users.Role;
import users.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.InvalidUserValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class ViewTicketsCmd extends Command {

    public ViewTicketsCmd(final ObjectMapper mapper) {
        super(mapper);
    }
    @Override
    protected void setValidationChain() {
        validationChain = new InvalidUserValidation();
        validationChain.setNextValidator(new UserRoleValidation(allowedUsers));
    }

    @Override
    protected void setAllowedUsers() {
        allowedUsers.add(Role.MANAGER);
        allowedUsers.add(Role.REPORTER);
        allowedUsers.add(Role.DEVELOPER);
    }

    @Override
    public ObjectNode execute(final TicketTrackingSim simulation, final CommandInput input) {
        // Validate command
        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            return createOutputWithDefaultDetails(input)
                    .put("error", validationError);
        }

        User user = simulation.findUserByName(input.getUsername());
        List<Ticket> visibleTickets = new ArrayList<>(user.getVisibleTickets(simulation, input));

        // Sort the tickets based on createdAt or id
        if (visibleTickets != null) {
            visibleTickets.sort(Comparator.comparing(Ticket::getCreatedAt)
                    .thenComparingInt(Ticket::getId));
        }

        ObjectNode finalOutput = createOutputWithDefaultDetails(input);
        ArrayNode ticketsOutput = mapper.createArrayNode();
        ObjectNode node;

        for (Ticket ticket : visibleTickets) {
            ticketsOutput.add(ticket.toJSON());
        }
        finalOutput.put("tickets", ticketsOutput);



        return finalOutput;
    }
}
