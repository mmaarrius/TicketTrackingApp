package factories;

import search.engine.filters.Filter;
import search.engine.filters.impl.BusinessPriorityFilter;
import search.engine.filters.impl.CreatedAfterFilter;
import search.engine.filters.impl.PerformanceScoreAboveFilter;
import search.engine.filters.impl.PerformanceScoreBelowFilter;
import search.engine.filters.impl.CreatedAtFilter;
import search.engine.filters.impl.CreatedBeforeFilter;
import search.engine.filters.impl.AvailableForAssignmentFilter;
import search.engine.filters.impl.KeywordsFilter;
import search.engine.filters.impl.ExpertiseAreaFilter;
import search.engine.filters.impl.TypeFilter;
import search.engine.filters.impl.SeniorityFilter;

public final class FilterFactory implements Factory<String, Filter<?>> {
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
