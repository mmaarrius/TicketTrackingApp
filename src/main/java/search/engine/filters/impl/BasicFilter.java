package search.engine.filters.impl;

import search.engine.filters.Filter;
import users.Role;

import java.util.ArrayList;
import java.util.List;

public abstract class BasicFilter<T> implements Filter<T> {
   protected final List<Role> allowedUsers = new ArrayList<>();

   @Override
   public final boolean isUserAllowed(final Role userRole) {
       return allowedUsers.contains(userRole);
   }
}
