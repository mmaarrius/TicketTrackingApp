package reports;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Getter;
import simulation.TicketTrackingSim;
import tickets.Bug;
import tickets.FeatureRequest;
import tickets.Ticket;
import tickets.UIFeedback;
import tickets.attributes.Status;

@Getter
public final class TicketRiskReport extends MetricReport {
    private static final int BUG_MAX_VAL = 12;
    private static final int FEATURE_MAX_VAL = 20;
    private static final int FEEDBACK_MAX_VAL = 100;

    public TicketRiskReport(final TicketTrackingSim simulation) {
        super(simulation, BUG_MAX_VAL, FEATURE_MAX_VAL, FEEDBACK_MAX_VAL);
    }

    @Override
    protected boolean checkTicket(final Ticket ticket) {
        return ticket.getStatus().equals(Status.IN_PROGRESS)
                || ticket.getStatus().equals(Status.OPEN);
    }

    @Override
    public Double calculateScore(final Bug bug) {
        int brut = bug.getFrequency().getValue()
                * bug.getSeverity().getValue();

        return calculateImpactFinal(brut, bugMaxValue);
    }

    @Override
    public Double calculateScore(final FeatureRequest feature) {
        int brut = feature.getBusinessValue().getValue()
                + feature.getCustomerDemand().getValue();
        return calculateImpactFinal(brut, featureMaxValue);
    }

    @Override
    public Double calculateScore(final UIFeedback feedback) {
        int brut = (11 - feedback.getUsabilityScore())
                * feedback.getBusinessValue().getValue();
        return calculateImpactFinal(brut, feedbackMaxValue);
    }

    @Override
    public ObjectNode toJSON(final ObjectMapper mapper) {
        ObjectNode reportNode = basicReportJSON(mapper);

        reportNode.set("riskByType", specificJsonDetails(mapper));

        return reportNode;
    }

    /**
     * Adds the specific details of every report.
     * @param mapper
     * @return
     */
    public ObjectNode specificJsonDetails(final ObjectMapper mapper) {
        ObjectNode riskNode = mapper.createObjectNode();
        riskNode.put("BUG", riskValueToString(typeScores[0]));
        riskNode.put("FEATURE_REQUEST", riskValueToString(typeScores[1]));
        riskNode.put("UI_FEEDBACK", riskValueToString(typeScores[2]));

        return riskNode;
    }

    /**
     * Converts the numerical risk value into a descriptive text label.
     * @param risk
     * @return
     */
    private String riskValueToString(final Double risk) {
        if (risk >= 0 && risk <= 24) {
            return "NEGLIGIBLE";
        } else if (risk >= 25 && risk <= 49) {
            return "MODERATE";
        } else if (risk >= 50 && risk <= 74) {
            return "SIGNIFICANT";
        } else {
            return "MAJOR";
        }
    }
}
