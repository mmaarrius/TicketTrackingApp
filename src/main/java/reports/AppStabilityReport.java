package reports;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import simulation.TicketTrackingSim;

import java.util.Arrays;

public final class AppStabilityReport implements Report {
    private TicketRiskReport riskReport;
    private CustomerImpactReport impactReport;
    private boolean isStable = false;
    private boolean isPartiallyStable = false;

    public AppStabilityReport(final TicketTrackingSim simulation) {
        generate(simulation);
    }

    @Override
    public void generate(final TicketTrackingSim simulation) {
        riskReport = new TicketRiskReport(simulation);
        impactReport = new CustomerImpactReport(simulation);

        // Checks if the app has at least 1 open/in_progress ticket
        if (riskReport.getTotalEligibleTickets() == 0) {
            isStable = true;
            return;
        }


        // Checks if all open tickets have negligible risk and minimal impact
        boolean allNegligible = Arrays.stream(riskReport.getTypeScores())
                .allMatch(score -> score <= 24);
        boolean allImpactsMinimal = Arrays.stream(impactReport.getTypeScores())
                .allMatch(score -> score < 50);
        if (allNegligible && allImpactsMinimal) {
            isStable = true;
            return;
        }

        // Checks if at least one open ticket has major risk
        boolean oneSignificantRisk = Arrays.stream(riskReport.getTypeScores())
                .anyMatch(score -> score >= 50);
        if (oneSignificantRisk) {
            isStable = false;
            return;
        }

        // All other cases results in a partially stable app
        isPartiallyStable = true;

    }

    @Override
    public ObjectNode toJSON(final ObjectMapper mapper) {
        ObjectNode basicData = riskReport.basicReportJSON(mapper);

        ObjectNode finalOutput = mapper.createObjectNode();
        finalOutput.put("totalOpenTickets", basicData.get("totalTickets"));
        finalOutput.set("openTicketsByType", basicData.get("ticketsByType"));
        finalOutput.set("openTicketsByPriority", basicData.get("ticketsByPriority"));


        finalOutput.set("riskByType", riskReport.specificJsonDetails(mapper));
        finalOutput.set("impactByType", impactReport.specificJsonDetails(mapper));
        if (isPartiallyStable) {
            finalOutput.put("appStability", "PARTIALLY_STABLE");
        } else if (isStable) {
            finalOutput.put("appStability", "STABLE");
        } else {
            finalOutput.put("appStability", "UNSTABLE");
        }

        return finalOutput;
    }
}
