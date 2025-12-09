package tickets;

import tickets.attributes.*;

public final class FeatureRequest extends Ticket {
    private BusinessValue businessValue;
    private CustomerDemand customerDemand;

    public static final class FeatureRequestBuilder
            extends TicketBuilder<FeatureRequest, FeatureRequestBuilder> {
        private BusinessValue businessValue;
        private CustomerDemand customerDemand;

        FeatureRequestBuilder(final int id, final String type, final String title,
                              final BusinessPriority businessPriority, final Status status,
                              final ExpertiseArea expertiseArea, final String reportedBy,
                              final BusinessValue businessValue,
                              final CustomerDemand customerDemand) {
            super(id, type, title, businessPriority, status, expertiseArea, reportedBy);
            this.businessValue = businessValue;
            this.customerDemand = customerDemand;
        }

        @Override
        public FeatureRequest build() {
            return new FeatureRequest(this);
        }
    }

    private FeatureRequest(final FeatureRequestBuilder builder) {
        this.id = builder.id;
        this.type = builder.type;
        this.title = builder.title;
        this.businessPriority = builder.businessPriority;
        this.status = builder.status;
        this.expertiseArea = builder.expertiseArea;
        this.reportedBy = builder.reportedBy;
        this.businessValue = builder.businessValue;
        this.customerDemand = builder.customerDemand;
    }
}
