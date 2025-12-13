package factories;

import fileio.CommandInput;
import fileio.TicketInput;
import tickets.Ticket;
import tickets.Bug;
import tickets.IdGenerator;
import tickets.UIFeedback;
import tickets.FeatureRequest;
import tickets.attributes.ExpertiseArea;
import tickets.attributes.BusinessValue;
import tickets.attributes.Frequency;
import tickets.attributes.CustomerDemand;
import tickets.attributes.Severity;
import tickets.attributes.BusinessPriority;

import java.time.LocalDate;

public class TicketFactory implements Factory<CommandInput, Ticket> {
    private final IdGenerator idGenerator = new IdGenerator();

    /**
     * Creates the concrete ticket object.
     * @param cmdInput
     * @return concrete ticket
     */
    public Ticket create(final CommandInput cmdInput) {
        TicketInput input = cmdInput.getParams();
        int id = idGenerator.nextId();
        LocalDate date = LocalDate.parse(cmdInput.getTimestamp());
        return switch (input.getType()) {
            case "BUG" ->
                new Bug.BugBuilder(id,
                        input.getType(),
                        input.getTitle(),
                        BusinessPriority.createPriority(input.getBusinessPriority()),
                        ExpertiseArea.createArea(input.getExpertiseArea()),
                        input.getReportedBy(),
                        date,
                        input.getExpectedBehavior(),
                        input.getActualBehavior(),
                        Frequency.createFrequency(input.getFrequency()),
                        Severity.createSeverity(input.getSeverity()))
                        .description(input.getDescription())
                        .environment(input.getEnvironment())
                        .errorCode(input.getErrorCode())
                        .build();
            case "FEATURE_REQUEST" ->
                new FeatureRequest.FeatureRequestBuilder(id,
                        input.getType(),
                        input.getTitle(),
                        BusinessPriority.createPriority(input.getBusinessPriority()),
                        ExpertiseArea.createArea(input.getExpertiseArea()),
                        input.getReportedBy(),
                        LocalDate.parse(cmdInput.getTimestamp()),
                        BusinessValue.createValue(input.getBusinessValue()),
                        CustomerDemand.createDemand(input.getCustomerDemand()))
                        .description(input.getDescription())
                        .build();
            case "UI_FEEDBACK" ->
                new UIFeedback.UIFeedbackBuilder(id,
                        input.getType(),
                        input.getTitle(),
                        BusinessPriority.createPriority(input.getBusinessPriority()),
                        ExpertiseArea.createArea(input.getExpertiseArea()),
                        input.getReportedBy(),
                        LocalDate.parse(cmdInput.getTimestamp()),
                        BusinessValue.createValue(input.getBusinessValue()),
                        input.getUsabilityScore())
                        .description(input.getDescription())
                        .uiElementId(input.getUiElementId())
                        .screenshotUrl(input.getScreenshotUrl())
                        .build();
            default -> throw new IllegalStateException("Unexpected value: " + input.getType());
        };
    }
}
