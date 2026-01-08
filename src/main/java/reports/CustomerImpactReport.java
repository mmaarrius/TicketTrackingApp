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
public final class CustomerImpactReport extends MetricReport {
    private static final int BUG_MAX_VAL = 48;
    private static final int FEATURE_MAX_VAL = 100;
    private static final int FEEDBACK_MAX_VAL = 100;

    public CustomerImpactReport(final TicketTrackingSim simulation) {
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
                * bug.getBusinessPriority().getValue()
                * bug.getSeverity().getValue();

        return calculateImpactFinal(brut, bugMaxValue);
    }

    @Override
    public Double calculateScore(final FeatureRequest feature) {
        int brut = feature.getCustomerDemand().getValue()
                * feature.getBusinessValue().getValue();

        return calculateImpactFinal(brut, featureMaxValue);
    }

    @Override
    public Double calculateScore(final UIFeedback feedback) {
        int brut = feedback.getBusinessValue().getValue()
                * feedback.getUsabilityScore();

        return calculateImpactFinal(brut, feedbackMaxValue);
    }

    @Override
    public ObjectNode toJSON(final ObjectMapper mapper) {
        ObjectNode reportNode = basicReportJSON(mapper);


        reportNode.set("customerImpactByType", specificJsonDetails(mapper));

        return reportNode;
    }

    /**
     * Adds specific details of the report.
     * @param mapper
     * @return
     */
    public ObjectNode specificJsonDetails(final ObjectMapper mapper) {
        ObjectNode impactNode = mapper.createObjectNode();
        impactNode.put("BUG", typeScores[0]);
        impactNode.put("FEATURE_REQUEST", typeScores[1]);
        impactNode.put("UI_FEEDBACK", typeScores[2]);

        return impactNode;
    }
}
