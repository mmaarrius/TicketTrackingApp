package search.engine.filters.impl;

import fileio.CommandInput;
import search.engine.SearchContext;
import search.engine.filters.Filter;
import tickets.Ticket;
import users.Role;

public final class BusinessPriorityFilter extends BasicFilter<Ticket> {
    public BusinessPriorityFilter() {
        allowedUsers.add(Role.DEVELOPER);
        allowedUsers.add(Role.MANAGER);
    }

    @Override
    public boolean check(final Ticket ticket, final CommandInput input,
                         final SearchContext context) {
        return ticket.getBusinessPriority().toString().equals(
                input.getFilters().getBusinessPriority());
    }
}
