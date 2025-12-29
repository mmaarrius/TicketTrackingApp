package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import users.Developer;
import users.Seniority;
import users.SeniorityAccess;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.List;


public final class SeniorityCompatibilityValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        Developer developer = (Developer) simulation.findUserByName(input.getUsername());
        if (developer == null) {
            return "Developer not found.";
        }

        Ticket ticket = simulation.findTicketById(input.getTicketID());
        if (ticket == null) {
            return "Ticket not found.";
        }

        Map<Seniority, SeniorityAccess> accessRules = simulation.getSeniorityCompMap();
        SeniorityAccess currentAccess = accessRules.get(developer.getSeniority());

        // Check the compatibility
        if (currentAccess.canAccess(ticket.getType(), ticket.getBusinessPriority())) {
            return validateNext(simulation, input);
        }

        List<String> requiredLevels = new ArrayList<>();
        for (Seniority level : Seniority.values()) {
            if (simulation.checkSeniorityAccess(level,
                    ticket.getType(), ticket.getBusinessPriority())) {
                requiredLevels.add(level.name());
            }
        }
        Collections.sort(requiredLevels);

        // Build the error message
        StringBuilder error = new StringBuilder();
        error.append("Developer ").append(developer.getUsername())
                .append(" cannot assign ticket ").append(ticket.getId())
                .append(" due to seniority level. Required: ")
                .append(String.join(", ", requiredLevels))
                .append("; Current: ").append(developer.getSeniority()).append(".");

        return error.toString();
    }
}
