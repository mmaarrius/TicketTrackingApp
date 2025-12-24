package commands.validators;

import fileio.CommandInput;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.attributes.ExpertiseArea;
import users.Developer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public final class ExpertiseCompatibilityValidation extends CommandValidator {
    @Override
    public String validate(final TicketTrackingSim simulation, final CommandInput input) {
        Developer developer = (Developer) simulation.findUserByName(input.getUsername());
        if (developer == null) {
            return "User not found.";
        }

        Ticket ticket = simulation.findTicketById(input.getTicketID());
        if (ticket == null) {
            return "Ticket not found.";
        }

        Map<ExpertiseArea, List<ExpertiseArea>> compatibilityMap = simulation.getExpertiseCompMap();
        ExpertiseArea userExp = developer.getExpertiseArea();
        ExpertiseArea ticketArea = ticket.getExpertiseArea();

        // Check the compatibility
        if (compatibilityMap.get(userExp).contains(ticketArea)) {
            return validateNext(simulation, input);
        }

        // Get the required expertises
        List<ExpertiseArea> requiredArea = new ArrayList<>();
        compatibilityMap.forEach(((expertise, zones) -> {
            if (zones.contains(ticketArea)) {
                requiredArea.add(expertise);
            }
        }));
        requiredArea.sort(Comparator.comparing(Enum::name));

        // Build the error message
        StringBuilder error = new StringBuilder();
        error.append("Developer ")
                .append(developer.getUsername())
                .append(" cannot assign ticket ")
                .append(ticket.getId())
                .append(" due to expertise area. Required: ");
        for (int i = 0; i < requiredArea.size(); i++) {
            error.append(requiredArea.get(i));
            if (i == requiredArea.size() - 1) {
                error.append(";");
            } else {
                error.append(", ");
            }
        }
        error.append(" Current: ")
                .append(developer.getExpertiseArea())
                .append(".");


        return error.toString();
    }
}
