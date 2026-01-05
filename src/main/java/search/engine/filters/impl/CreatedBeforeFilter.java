package search.engine.filters.impl;

import fileio.CommandInput;
import search.engine.SearchContext;
import search.engine.filters.Filter;
import tickets.Ticket;

import java.time.LocalDate;

public final class CreatedBeforeFilter implements Filter<Ticket> {
    @Override
    public boolean check(final Ticket ticket, final CommandInput input,
                         final SearchContext context) {
        LocalDate createdAt = ticket.getCreatedAt();
        LocalDate createdBefore = LocalDate.parse(input.getFilters().getCreatedBefore());
        return createdAt.isBefore(createdBefore);
    }
}
