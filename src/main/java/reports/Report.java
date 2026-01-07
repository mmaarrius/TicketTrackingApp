package reports;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import tickets.Bug;
import tickets.FeatureRequest;
import tickets.Ticket;
import tickets.UIFeedback;
import tickets.attributes.BusinessPriority;
import tickets.attributes.Status;

import java.util.ArrayList;
import java.util.List;

public abstract class Report {
    protected static final double MAX_SCORE = 100.0;
    protected int totalTickets = 0;
    protected int[] ticketsByType = new int[3];
    protected int[] ticketsByPriority = new int[BusinessPriority.values().length];
    protected Double[] efficiencyByType = new Double[3];

    protected final int bugMaxValue;
    protected final int featureMaxValue;
    protected final int feedbackMaxValue;

    public Report(final List<Ticket> tickets, final int bugMaxValue,
                  final int featureMaxValue, final int feedbackMaxValue) {
        this.bugMaxValue = bugMaxValue;
        this.featureMaxValue = featureMaxValue;
        this.feedbackMaxValue = feedbackMaxValue;
        generate(tickets);
    }

    /**
     * Generate the report. All data is placed in the class fields.
     * @param tickets
     */
    public void generate(final List<Ticket> tickets) {
        List<Double> bugScores = new ArrayList<>();
        List<Double> featureScores = new ArrayList<>();
        List<Double> feedbackScores = new ArrayList<>();

        for (Ticket ticket : tickets) {
            if (ticket.getStatus().equals(Status.CLOSED)
                    || ticket.getStatus().equals(Status.RESOLVED)) {
                continue;
            }
            totalTickets++;

            ticketsByPriority[ticket.getBusinessPriority().ordinal()]++;

            switch (ticket.getType()) {
                case "BUG" -> {
                    bugScores.add(calculateScore((Bug) ticket));
                    ticketsByType[0]++;
                }
                case "FEATURE_REQUEST" -> {
                    featureScores.add(calculateScore((FeatureRequest) ticket));
                    ticketsByType[1]++;
                }
                case "UI_FEEDBACK" -> {
                    feedbackScores.add(calculateScore((UIFeedback) ticket));
                    ticketsByType[2]++;
                }
                default -> {

                }
            }
        }

        efficiencyByType[0] = calculateAverageImpact(bugScores);
        efficiencyByType[1] = calculateAverageImpact(featureScores);
        efficiencyByType[2] = calculateAverageImpact(feedbackScores);
    }

    /**
     * Calculates score for bug ticket.
     * @param bug
     * @return
     */
    public abstract Double calculateScore(Bug bug);

    /**
     * Calculates score for feature ticket.
     * @param feature
     * @return
     */
    public abstract Double calculateScore(FeatureRequest feature);

    /**
     * Calculates score for feedback ticket.
     * @param feedback
     * @return
     */
    public abstract Double calculateScore(UIFeedback feedback);

    /**
     * Helper method for calculating score.
     * @param baseScore
     * @param maxValue
     * @return
     */
    protected double calculateImpactFinal(final double baseScore, final double maxValue) {
        return round(Math.min(MAX_SCORE, (baseScore * MAX_SCORE) / maxValue));
    }

    /**
     * Helper method for finding the average of the scores.
     * @param scores
     * @return
     */
    protected double calculateAverageImpact(final List<Double> scores) {
        return scores.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    private double round(final Double value) {
        if (value == null || value.isNaN()) {
            return 0.0;
        }
        return Math.round(value * MAX_SCORE) / MAX_SCORE;
    }

    /**
     * Retrieves report as json.
     * @param mapper
     * @return
     */
    public ObjectNode toJson(final ObjectMapper mapper) {
        ObjectNode reportNode = mapper.createObjectNode();

        reportNode.put("totalTickets", totalTickets);

        ObjectNode typeNode = mapper.createObjectNode();
        typeNode.put("BUG", ticketsByType[0]);
        typeNode.put("FEATURE_REQUEST", ticketsByType[1]);
        typeNode.put("UI_FEEDBACK", ticketsByType[2]);
        reportNode.set("ticketsByType", typeNode);

        ObjectNode priorityNode = mapper.createObjectNode();

        BusinessPriority[] priorities = BusinessPriority.values();
        for (int i = 0; i < priorities.length; i++) {
            priorityNode.put(priorities[i].name(), ticketsByPriority[i]);
        }
        reportNode.set("ticketsByPriority", priorityNode);

        ObjectNode impactNode = mapper.createObjectNode();
        impactNode.put("BUG", efficiencyByType[0]);
        impactNode.put("FEATURE_REQUEST", efficiencyByType[1]);
        impactNode.put("UI_FEEDBACK", efficiencyByType[2]);
        reportNode.set("customerImpactByType", impactNode);

        return reportNode;
    }
}
