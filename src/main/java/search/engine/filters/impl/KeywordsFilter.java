package search.engine.filters.impl;

import fileio.CommandInput;
import search.engine.SearchContext;
import tickets.Ticket;
import users.Role;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public final class KeywordsFilter extends BasicFilter<Ticket> {
    public KeywordsFilter() {
        allowedUsers.add(Role.MANAGER);
    }

    @Override
    public boolean check(final Ticket ticket, final CommandInput input,
                         final SearchContext context) {
        List<String> keywords = List.of(input.getFilters().getKeywords());
        if (keywords.isEmpty()) {
            return true;
        }

        String searchableText =
                (ticket.getTitle() + " " + ticket.getDescription()).toLowerCase();

        String[] words = searchableText.split("\\W+");

        Set<String> matched = new TreeSet<>();

        for (String word : words) {
            for (String keyword : keywords) {
                if (word.toLowerCase().contains(keyword.toLowerCase())) {
                    matched.add(word);
                }
            }
        }

        if (matched.isEmpty()) {
            return false;
        }

        context.addMatchingWords(ticket, new ArrayList<>(matched));
        return true;
    }
}
