package search.engine;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import factories.FilterFactory;
import fileio.CommandInput;
import lombok.Getter;
import search.engine.filters.Filter;
import users.User;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * Generic search engine that can filter and return objects of type SoughtObj.
 * @param <SoughtObj>
 */
public final class SearchEngine<SoughtObj> {
    @Getter
    private SearchContext context;

    public SearchEngine(final SearchContext context) {
        this.context = context;
    }

    /**
     * Retrieves the list of active filters from the command input.
     * @param input
     * @return
     */
    private List<Filter<SoughtObj>> getFilters(final CommandInput input) {
        FilterFactory factory = context.getSimulation().getFilterFactory();
        User user = context.getSimulation().findUserByName(input.getUsername());

        ObjectMapper mapper = new ObjectMapper();

        // For getting the name of the filter
        JsonNode filtersNode = mapper.valueToTree(input.getFilters());

        List<Filter<SoughtObj>> activeFilters = new ArrayList<>();

        // Extracts the filters
        Iterator<Map.Entry<String, JsonNode>> fields = filtersNode.fields();
        while (fields.hasNext()) {
            Map.Entry<String, JsonNode> field = fields.next();
            String key = field.getKey();
            JsonNode value = field.getValue();

            if (!key.equals("searchType")
                    && value != null
                    && !value.isNull()
                    && !value.isMissingNode()) {
                Filter<SoughtObj> filter = (Filter<SoughtObj>) factory.create(key);
                if (filter != null && filter.isUserAllowed(user.getRole())) {
                    activeFilters.add(filter);
                }
            }
        }

        return activeFilters;
    }

    /**
     * Checks if an object passes all the active filters.
     * @param obj
     * @param input
     * @return
     */
    private boolean validateObj(final SoughtObj obj, final CommandInput input) {
        for (Filter<SoughtObj> filter : getFilters(input)) {
            if (!filter.check(obj, input, context)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Searches the given pool of objects and returns those that match
     * the active filters.
     * @param pool
     * @param input
     * @return
     */
    public List<SoughtObj> searchObj(final List<SoughtObj> pool,
                                     final CommandInput input) {
        List<SoughtObj> soughtObjs = new ArrayList<>();

        for (SoughtObj obj : pool) {
            if (validateObj(obj, input)) {
                soughtObjs.add(obj);
            }
        }

        return soughtObjs;
    }
}
