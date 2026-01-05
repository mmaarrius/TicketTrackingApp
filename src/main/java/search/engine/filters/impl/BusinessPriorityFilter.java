package search.engine.filters.impl;

import fileio.CommandInput;
import search.engine.SearchContext;
import search.engine.filters.Filter;
import tickets.Ticket;

public final class BusinessPriorityFilter implements Filter<Ticket> {
    @Override
    public boolean check(final Ticket ticket, final CommandInput input,
                         final SearchContext context) {
        return ticket.getBusinessPriority().toString().equals(
                input.getFilters().getBusinessPriority());
    }
}
