package search.engine.filters;

import fileio.CommandInput;
import search.engine.SearchContext;
import users.Role;

/**
 * Generic interface for filtering search results.
 * @param <SoughtObj> the type of object to be filtered (e.g., Ticket, Developer)
 */
public interface Filter<SoughtObj> {
    /**
     * This method checks if the object pass the rule of filtering.
     * @param obj
     * @param input
     * @param context
     * @return
     */
    boolean check(SoughtObj obj, CommandInput input, SearchContext context);

    /**
     * This method checks if the filter can
     * be used by the current user.
     * @param userRole
     * @return
     */
    boolean isUserAllowed(final Role userRole);
}
