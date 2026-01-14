package reports;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import simulation.TicketTrackingSim;
import tickets.Bug;
import tickets.FeatureRequest;
import tickets.Ticket;
import tickets.UIFeedback;
import tickets.attributes.Status;

import java.time.temporal.ChronoUnit;

public final class ResolutionEfficiencyReport extends MetricReport {
    private static final int BUG_MAX_VAL = 70;
    private static final int FEATURE_MAX_VAL = 20;
    private static final int FEEDBACK_MAX_VAL = 20;

    public ResolutionEfficiencyReport(final TicketTrackingSim simulation) {
        super(simulation, BUG_MAX_VAL, FEATURE_MAX_VAL, FEEDBACK_MAX_VAL);
    }

    @Override
    protected boolean checkTicket(final Ticket ticket) {
        return ticket.getStatus().equals(Status.CLOSED)
                || ticket.getStatus().equals(Status.RESOLVED);
    }

    @Override
    Double calculateScore(final Bug bug) {
        double brut = (bug.getFrequency().getValue() + bug.getSeverity().getValue())
                * 10.0 / calculateDaysToRezolve(bug);
        return calculateImpactFinal(brut, bugMaxValue);
    }

    @Override
    public Double calculateScore(final FeatureRequest feature) {
        double brut = (double) (feature.getBusinessValue().getValue()
                + feature.getCustomerDemand().getValue())
                / calculateDaysToRezolve(feature);

        return calculateImpactFinal(brut, featureMaxValue);
    }

    @Override
    public Double calculateScore(final UIFeedback feedback) {
        double brut = (double) (feedback.getUsabilityScore()
                + feedback.getBusinessValue().getValue())
                / calculateDaysToRezolve(feedback);

        return calculateImpactFinal(brut, feedbackMaxValue);
    }

    @Override
    public ObjectNode toJSON(final ObjectMapper mapper) {
        ObjectNode reportNode = basicReportJSON(mapper);

        ObjectNode efficiencyNode = mapper.createObjectNode();
        efficiencyNode.put("BUG", typeScores[0]);
        efficiencyNode.put("FEATURE_REQUEST", typeScores[1]);
        efficiencyNode.put("UI_FEEDBACK", typeScores[2]);
        reportNode.set("efficiencyByType", efficiencyNode);

        return reportNode;
    }

    /**
     * Calculates the days between assigning the ticket
     * and solving it.
     * @param ticket
     * @return
     */
    private int calculateDaysToRezolve(final Ticket ticket) {
        return (int) ChronoUnit.DAYS.between(
                ticket.getAssignedAt(),
                ticket.getSolvedAt()) + 1;
    }
}
