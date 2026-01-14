package search.engine;

import lombok.Getter;
import simulation.TicketTrackingSim;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Holds the state of the simulation and stores the matching words
 * for found objects during search.
 */
public final class SearchContext {
    @Getter
    private final TicketTrackingSim simulation;
    private final Map<Object, List<String>> matchingWords = new HashMap<>();

    public SearchContext(final TicketTrackingSim simulation) {
        this.simulation = simulation;
    }

    /**
     * Adds the list of matching words found in the title
     * or description for a specific object.
     * @param obj
     * @param words
     */
    public void addMatchingWords(final Object obj, final List<String> words) {
        matchingWords.put(obj, words);
    }

    /**
     * Get the list of matching words for a specific object
     * or an empty list if no words were found.
     * @param obj
     * @return
     */
    public List<String> getObjMatchingWords(final Object obj) {
        return matchingWords.getOrDefault(obj, List.of());
    }

    /**
     * Reset the context of searching.
     */
    public void reset() {
        matchingWords.clear();
    }
}
