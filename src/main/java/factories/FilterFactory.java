package factories;

import search.engine.filters.Filter;
import search.engine.filters.impl.*;

public class FilterFactory implements Factory<String, Filter<?>> {
    @Override
    public Filter<?> create(final String filterName) {
        return switch (filterName) {
            // Ticket filters
            case "businessPriority" -> new BusinessPriorityFilter();
            case "createdAt" -> new CreatedAtFilter();
            case "type" -> new TypeFilter();
            case "createdBefore" -> new CreatedBeforeFilter();
            case "createdAfter" -> new CreatedAfterFilter();
            case "availableForAssignment" -> new AvailableForAssignmentFilter();
            case "keywords" -> new KeywordsFilter();

            // Developer filters
            case "expertiseArea" -> new ExpertiseAreaFilter();
            case "seniority" -> new SeniorityFilter();
            case "performanceScoreAbove" -> new PerformanceScoreAboveFilter();
            case "performanceScoreBelow" -> new PerformanceScoreBelowFilter();

            default -> throw new IllegalArgumentException("Unknown filter" + filterName);
        };
    }
}
