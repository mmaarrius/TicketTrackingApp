package reports;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Getter;
import simulation.TicketTrackingSim;
import tickets.Ticket;
import tickets.attributes.Status;
import users.Developer;
import users.Manager;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public final class PerformanceReport implements Report {
    private final String managerName;
    private final String currTime;
    @Getter
    private final List<ObjectNode> reportData = new ArrayList<>();

    public PerformanceReport(final TicketTrackingSim simulation,
                             final String managerName,
                             final String currTime) {
        this.managerName = managerName;
        this.currTime = currTime;
        generate(simulation);
    }

    @Override
    public void generate(final TicketTrackingSim simulation) {
        Manager manager = (Manager) simulation.findUserByName(managerName);
        if (manager == null) {
            return;
        }

        LocalDate current = LocalDate.parse(currTime);
        LocalDate lastMonthDate = current.minusMonths(1);
        int targetMonth = lastMonthDate.getMonthValue();
        int targetYear = lastMonthDate.getYear();

        // Sorting developers by username
        List<String> sortedSubNames = manager.getSubordinates().stream()
                .sorted()
                .collect(Collectors.toList());

        for (String devName : sortedSubNames) {
            Developer dev = (Developer) simulation.findUserByName(devName);
            if (dev == null) {
                continue;
            }

            // Get the tickets resolved by the dev
            List<Ticket> closedTickets = simulation.getTickets().stream()
                    .filter(t -> t.getAssignedTo() != null && t.getAssignedTo().equals(devName))
                    .filter(t -> t.getStatus() == Status.CLOSED)
                    .filter(t -> t.getSolvedAt() != null
                            && t.getSolvedAt().getMonthValue() == targetMonth
                            && t.getSolvedAt().getYear() == targetYear)
                    .collect(Collectors.toList());

            double score = 0;
            double avgResTime = 0;

            if (!closedTickets.isEmpty()) {
                // Calculate average resolution time
                long totalDays = 0;
                int highPriorityCount = 0;
                int bugs = 0, features = 0, ui = 0;

                for (Ticket t : closedTickets) {
                    totalDays += ChronoUnit.DAYS.between(t.getAssignedAt(), t.getSolvedAt()) + 1;

                    if (t.getBusinessPriority().name().equals("HIGH")
                            || t.getBusinessPriority().name().equals("CRITICAL")) {
                        highPriorityCount++;
                    }

                    switch (t.getType()) {
                        case "BUG" -> bugs++;
                        case "FEATURE_REQUEST" -> features++;
                        case "UI_FEEDBACK" -> ui++;
                        default -> { }
                    }
                }

                avgResTime = (double) totalDays / closedTickets.size();
                double diversity = ticketDiversityFactor(bugs, features, ui);

                // Compute the score based on the dev seniority
                score = switch (dev.getSeniority()) {
                    case JUNIOR -> Math.max(0, 0.5 * closedTickets.size() - diversity) + 5;
                    case MID -> Math.max(0, 0.5 * closedTickets.size()
                            + 0.7 * highPriorityCount - 0.3 * avgResTime)
                            + 15;
                    case SENIOR -> Math.max(0, 0.5 * closedTickets.size()
                            + 1.0 * highPriorityCount - 0.5 * avgResTime) + 30;
                };
            }

            double finalScore = Math.round(score * 100.0) / 100.0;
            double finalAvgTime = Math.round(avgResTime * 100.0) / 100.0;

            // Update the dev field
            dev.setPerformanceScore(finalScore);

            ObjectMapper mapper = new ObjectMapper();
            ObjectNode devNode = mapper.createObjectNode();
            devNode.put("username", dev.getUsername());
            devNode.put("closedTickets", closedTickets.size());
            devNode.put("averageResolutionTime", finalAvgTime);
            devNode.put("performanceScore", finalScore);
            devNode.put("seniority", dev.getSeniority().name());
            reportData.add(devNode);
        }
    }

    /**
     * Calculates the arithmetic mean of three different types of resolved tickets.
     * @param bug
     * @param feature
     * @param ui
     * @return
     */
    public static double averageResolvedTicketType(final int bug, final int feature, final int ui) {
        return (bug + feature + ui) / 3.0;
    }

    /**
     * Calculates standard deviation.
     * @param bug
     * @param feature
     * @param ui
     * @return
     */
    public static double standardDeviation(final int bug, final int feature, final int ui) {
        double mean = averageResolvedTicketType(bug, feature, ui);
        double variance = (Math.pow(bug - mean, 2) + Math.pow(feature - mean, 2) + Math.pow(ui - mean, 2)) / 3.0;
        return Math.sqrt(variance);
    }

    /**
     * Calculates tickets diversity.
     * @param bug
     * @param feature
     * @param ui
     * @return
     */
    public static double ticketDiversityFactor(final int bug, final int feature, final int ui) {
        double mean = averageResolvedTicketType(bug, feature, ui);
        if (mean == 0) {
            return 0.0;
        }
        return standardDeviation(bug, feature, ui) / mean;
    }

    @Override
    public ObjectNode toJSON(final ObjectMapper mapper) {
        ObjectNode root = mapper.createObjectNode();
        ArrayNode reportArray = root.putArray("report");
        reportData.forEach(reportArray::add);
        return root;
    }
}
