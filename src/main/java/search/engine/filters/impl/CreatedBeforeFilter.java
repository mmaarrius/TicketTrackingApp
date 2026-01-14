package search.engine.filters.impl;

import fileio.CommandInput;
import fileio.TicketInput;
import search.engine.SearchContext;
import search.engine.filters.Filter;
import tickets.Ticket;
import users.Role;

import java.time.LocalDate;

public final class CreatedBeforeFilter extends BasicFilter<Ticket> {
    public CreatedBeforeFilter() {
        allowedUsers.add(Role.MANAGER);
        allowedUsers.add(Role.DEVELOPER);
    }

    @Override
    public boolean check(final Ticket ticket, final CommandInput input,
                         final SearchContext context) {
        LocalDate createdAt = ticket.getCreatedAt();
        LocalDate createdBefore = LocalDate.parse(input.getFilters().getCreatedBefore());
        return createdAt.isBefore(createdBefore);
    }
}
