package search.engine.filters.impl;

import fileio.CommandInput;
import search.engine.SearchContext;
import search.engine.filters.Filter;
import users.Developer;
import users.Role;

public final class ExpertiseAreaFilter extends BasicFilter<Developer> {
    public ExpertiseAreaFilter() {
        allowedUsers.add(Role.MANAGER);
    }

    @Override
    public boolean check(final Developer developer, final CommandInput input,
                         final SearchContext context) {
        return developer.getExpertiseArea().toString().equals(
                input.getFilters().getExpertiseArea()
        );
    }
}
