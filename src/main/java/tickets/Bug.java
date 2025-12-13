package tickets;

import lombok.Getter;
import lombok.Setter;
import tickets.attributes.ExpertiseArea;
import tickets.attributes.Severity;
import tickets.attributes.Frequency;
import tickets.attributes.BusinessPriority;

import java.time.LocalDate;

@Setter
@Getter
public final class Bug extends Ticket {
    private String expectedBehavior;
    private String actualBehavior;
    private Frequency frequency;
    private Severity severity;

    /* optional fields */
    private String environment;
    private int errorCode;

    public static final class BugBuilder extends TicketBuilder<Bug, BugBuilder> {
        /* mandatory */
        private String expectedBehavior;
        private String actualBehavior;
        private Frequency frequency;
        private Severity severity;

        /* optional fields */
        private String environment = null;
        private int errorCode = 0;

        public BugBuilder(final int id, final String type, final String title,
                          final BusinessPriority businessPriority,
                          final ExpertiseArea expertiseArea, final String reportedBy,
                          final LocalDate createdAt,
                          final String expectedBehavior, final String actualBehavior,
                          final Frequency frequency, final Severity severity) {
            super(id, type, title, businessPriority, expertiseArea, reportedBy, createdAt);
            this.expectedBehavior = expectedBehavior;
            this.actualBehavior = actualBehavior;
            this.frequency = frequency;
            this.severity = severity;
        }

        /**
         * Set the optional environment variable.
         * @param env
         * @return the modified builder
         */
        public BugBuilder environment(final String env) {
            this.environment = env;
            return this;
        }

        /**
         * Set the the optional error code variable.
         * @param err
         * @return the modified builder
         */
        public BugBuilder errorCode(final int err) {
            this.errorCode = err;
            return this;
        }

        @Override
        public Bug build() {
            return new Bug(this);
        }
    }

    private Bug(final BugBuilder builder) {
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
        this.expectedBehavior = builder.expectedBehavior;
        this.actualBehavior = builder.actualBehavior;
        this.frequency = builder.frequency;
        this.severity = builder.severity;
        this.environment = builder.environment;
        this.errorCode = builder.errorCode;
    }
}
