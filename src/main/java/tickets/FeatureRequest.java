package tickets;

import lombok.Getter;
import tickets.attributes.BusinessPriority;
import tickets.attributes.BusinessValue;
import tickets.attributes.CustomerDemand;
import tickets.attributes.ExpertiseArea;

import java.time.LocalDate;

@Getter
public final class FeatureRequest extends Ticket {
    private BusinessValue businessValue;
    private CustomerDemand customerDemand;

    public static final class FeatureRequestBuilder
            extends TicketBuilder<FeatureRequest, FeatureRequestBuilder> {
        private BusinessValue businessValue;
        private CustomerDemand customerDemand;

        public FeatureRequestBuilder(final int id, final String type, final String title,
                                     final BusinessPriority businessPriority,
                                     final ExpertiseArea expertiseArea, final String reportedBy,
                                     final LocalDate createdAt, final BusinessValue businessValue,
                                     final CustomerDemand customerDemand) {
            super(id, type, title, businessPriority, expertiseArea, reportedBy, createdAt);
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
        if (builder.status != null) {
            this.status = builder.status;
        }
        this.expertiseArea = builder.expertiseArea;
        this.reportedBy = builder.reportedBy;
        this.createdAt = builder.createdAt;
        this.businessValue = builder.businessValue;
        this.customerDemand = builder.customerDemand;
    }
}
