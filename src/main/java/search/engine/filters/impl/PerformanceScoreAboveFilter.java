package search.engine.filters.impl;

import fileio.CommandInput;
import search.engine.SearchContext;
import users.Developer;
import users.Role;

public final class PerformanceScoreAboveFilter extends BasicFilter<Developer> {
    public PerformanceScoreAboveFilter() {
        allowedUsers.add(Role.MANAGER);
    }

    @Override
    public boolean check(final Developer developer, final CommandInput input,
                         final SearchContext context) {
        return developer.getPerformanceScore() >= input.getFilters().getPerformanceScoreAbove();
    }
}
