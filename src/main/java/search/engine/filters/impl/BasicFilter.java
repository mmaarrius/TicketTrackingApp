package search.engine.filters.impl;

import fileio.CommandInput;
import search.engine.SearchContext;
import search.engine.filters.Filter;
import tickets.attributes.Status;
import users.Role;

import java.util.ArrayList;
import java.util.List;

public abstract class BasicFilter<T> implements Filter<T> {
   List<Role> allowedUsers = new ArrayList<>();

   @Override
   public boolean isUserAllowed(final Role userRole) {
       return allowedUsers.contains(userRole);
   }
}
