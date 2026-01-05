package search.engine.filters.impl;

import fileio.CommandInput;
import search.engine.SearchContext;
import search.engine.filters.Filter;
import users.Developer;

public final class PerformanceScoreAboveFilter implements Filter<Developer> {
    @Override
    public boolean check(final Developer developer, final CommandInput input,
                         final SearchContext context) {
        return developer.getPerformanceScore() > input.getFilters().getPerformanceScoreAbove();
    }
}
