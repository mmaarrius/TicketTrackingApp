package search.engine.filters.impl;

import fileio.CommandInput;
import search.engine.SearchContext;
import search.engine.filters.Filter;
import tickets.Ticket;

import java.time.LocalDate;

public final class CreatedAfterFilter implements Filter<Ticket> {
    @Override
    public boolean check(final Ticket ticket, final CommandInput input,
                         final SearchContext context) {
        LocalDate createdAt = ticket.getCreatedAt();
        LocalDate createdAfter = LocalDate.parse(input.getFilters().getCreatedAfter());

        return createdAt.isAfter(createdAfter);
    }
}
