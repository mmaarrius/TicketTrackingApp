package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.InvalidUserValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.actions.Action;
import users.Role;
import users.User;

import java.util.List;
import java.util.Map;

public final class ViewTicketHistory extends Command {
    public ViewTicketHistory(final ObjectMapper mapper) {
        super(mapper);
    }

    @Override
    protected void setAllowedUsers() {
        allowedUsers.add(Role.DEVELOPER);
        allowedUsers.add(Role.MANAGER);
    }

    @Override
    protected void setValidationChain() {
        validationChain = new InvalidUserValidation();
        validationChain.setNextValidator(new UserRoleValidation(allowedUsers));
    }

    @Override
    public ObjectNode execute(final TicketTrackingSim simulation,
                              final CommandInput input) {
        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            return createOutputWithDefaultDetails(input)
                    .put("error", validationError);
        }

        User user = simulation.findUserByName(input.getUsername());

        Map<Ticket, List<Action>> sortedTickets = user.getVisibleHistories(simulation);

        ArrayNode ticketsHistory = mapper.createArrayNode();

        for (Ticket ticket : sortedTickets.keySet()) {
            ObjectNode ticketNode = mapper.createObjectNode();

            ticketNode.put("id", ticket.getId())
                    .put("title", ticket.getTitle())
                    .put("status", ticket.getStatus().toString())
                    .set("actions", mapper.valueToTree(sortedTickets.get(ticket)));
            ticketNode.set("comments", ticket.commentsToJSON());

            ticketsHistory.add(ticketNode);
        }

        return createOutputWithDefaultDetails(input)
                .putPOJO("ticketHistory", ticketsHistory);
    }
}
