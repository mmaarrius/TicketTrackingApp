package reports;

import tickets.Bug;
import tickets.FeatureRequest;
import tickets.Ticket;
import tickets.UIFeedback;

import java.util.List;

public final class CustomerImpactReport extends Report {
    private static final int BUG_MAX_VAL = 48;
    private static final int FEATURE_MAX_VAL = 100;
    private static final int FEEDBACK_MAX_VAL = 100;

    public CustomerImpactReport(final List<Ticket> tickets) {
        super(tickets, BUG_MAX_VAL, FEATURE_MAX_VAL, FEEDBACK_MAX_VAL);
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
}
