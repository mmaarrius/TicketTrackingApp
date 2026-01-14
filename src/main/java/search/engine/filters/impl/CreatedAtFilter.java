package search.engine.filters.impl;

import fileio.CommandInput;
import search.engine.SearchContext;
import search.engine.filters.Filter;
import tickets.Ticket;
import users.Role;

public final class CreatedAtFilter extends BasicFilter<Ticket> {
    public CreatedAtFilter() {
        allowedUsers.add(Role.MANAGER);
        allowedUsers.add(Role.DEVELOPER);
    }

    @Override
    public boolean check(final Ticket ticket, final CommandInput input,
                         final SearchContext context) {
        return ticket.getCreatedAt().toString().equals(
                input.getFilters().getCreatedAt()
        );
    }
}
