package fileio;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TicketInput {
    private String type;
    private String title;
    private String businessPriority;
    private String status;
    private String expertiseArea;
    private String reportedBy;
    private String description;
    private String expectedBehavior;
    private String actualBehavior;
    private String frequency;
    private String severity;
    private String environment;
    private int errorCode;
    private String businessValue;
    private String customerDemand;
    private int usabilityScore;
    private String uiElementId;
    private String screenshotUrl;
}
