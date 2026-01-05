package fileio;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@JsonIgnoreProperties(ignoreUnknown = true)
public final class FilterInput {
    private String searchType;

    private String businessPriority;
    private String type;
    private String createdAt;
    private Boolean availableForAssignment;
    private String createdBefore;
    private String createdAfter;

    private String[] keywords;
    private String expertiseArea;
    private String seniority;
    private Double performanceScoreAbove;
    private Double performanceScoreBelow;
}
