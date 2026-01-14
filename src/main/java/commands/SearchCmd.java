package commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.InvalidUserValidation;
import commands.validators.UserRoleValidation;
import fileio.CommandInput;
import search.engine.SearchContext;
import search.engine.SearchEngine;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import users.Developer;
import users.Role;
import users.User;

import java.util.List;

public final class SearchCmd extends Command {
    public SearchCmd(final ObjectMapper mapper) {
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
    public ObjectNode execute(final TicketTrackingSim simulation, final CommandInput input) {
        ObjectNode finalOutput = createOutputWithDefaultDetails(input);

        String validationError = validationChain.validate(simulation, input);
        if (validationError != null) {
            return finalOutput.put("error", validationError);
        }

        finalOutput.put("searchType", input.getFilters().getSearchType());
        User user = simulation.findUserByName(input.getUsername());

        if (input.getFilters().getSearchType().equals("TICKET")) {
            SearchEngine<Ticket> ticketSearchEngine = simulation.getTicketSearchEngine();
            SearchContext context = ticketSearchEngine.getContext();
            context.reset();

            // Search through the tickets
            List<Ticket> ticketsFound = ticketSearchEngine.searchObj(
                    user.getVisibleTickets(simulation, input),
                    input
            );

            // Create the output
            ArrayNode results = mapper.createArrayNode();
            for (Ticket ticket : ticketsFound) {
                ObjectNode ticketOutput = ticket.toJSON();

                // Removes unnecessary fields
                ticketOutput.remove("assignedAt");
                ticketOutput.remove("assignedTo");
                ticketOutput.remove("comments");

                if (user.getRole().equals(Role.MANAGER)) {
                    ticketOutput.putPOJO("matchingWords", context.getObjMatchingWords(ticket));
                }
                results.add(ticketOutput);
            }
            return finalOutput.putPOJO("results", results);
        } else {
            SearchEngine<Developer> devSearchEngine = simulation.getDevSearchEngine();
            devSearchEngine.getContext().reset();

            // Search through developers
            List<Developer> devsFound = devSearchEngine.searchObj(
                    user.getVisibleDevs(simulation, input),
                    input
            );

            return finalOutput.putPOJO("results", devsFound);
        }
    }
}
