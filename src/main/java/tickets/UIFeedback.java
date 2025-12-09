package tickets;

import lombok.Getter;
import lombok.Setter;
import tickets.attributes.BusinessPriority;
import tickets.attributes.BusinessValue;
import tickets.attributes.ExpertiseArea;
import tickets.attributes.Status;

@Getter
@Setter
public final class UIFeedback extends Ticket {
    private BusinessValue businessValue;
    private int usabilityScore;

    /* optional fields */
    private String uiElementId;
    private String screenshotUrl;
    private String suggestedFix;

    public static final class UIFeedbackBuilder
            extends TicketBuilder<UIFeedback, UIFeedbackBuilder> {
        private BusinessValue businessValue;
        private int usabilityScore;

        /* optional fields */
        private String uiElementId = null;
        private String screenshotUrl = null;
        private String suggestedFix = null;

        public UIFeedbackBuilder(final int id, final String type, final String title,
                                 final BusinessPriority businessPriority, final Status status,
                                 final ExpertiseArea expertiseArea, final String reportedBy,
                                 final BusinessValue businessValue, final int usabilityScore) {
            super(id, type, title, businessPriority, status, expertiseArea, reportedBy);
            this.businessValue = businessValue;
            this.usabilityScore = usabilityScore;
        }

        /**
         * Set the optional ui element id variable.
         * @param id
         * @return the modified builder
         */
        public UIFeedbackBuilder uiElementId(String id) {
            this.uiElementId = id;
            return this;
        }

        /**
         * Set the optional screenshot url variable.
         * @param scrUrl
         * @return the modified builder
         */
        public UIFeedbackBuilder screenshotUrl(String scrUrl) {
            this.screenshotUrl = scrUrl;
            return this;
        }

        public UIFeedbackBuilder suggestedFix(String suggestedFix) {
            this.suggestedFix = suggestedFix;
            return this;
        }

        public UIFeedback build() {
            return new UIFeedback(this);
        }
    }

    private UIFeedback(final UIFeedbackBuilder builder) {
        this.id = builder.id;
        this.type = builder.type;
        this.title = builder.title;
        this.businessPriority = builder.businessPriority;
        this.status = builder.status;
        this.expertiseArea = builder.expertiseArea;
        this.reportedBy = builder.reportedBy;
        this.businessValue = builder.businessValue;
        this.usabilityScore = builder.usabilityScore;
    }
}
