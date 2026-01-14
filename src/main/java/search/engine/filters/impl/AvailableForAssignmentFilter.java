package search.engine.filters.impl;

import commands.validators.CommandValidator;
import commands.validators.DevInMilestoneValidation;
import commands.validators.ExpertiseCompatibilityValidation;
import commands.validators.SeniorityCompatibilityValidation;
import fileio.CommandInput;
import search.engine.SearchContext;
import search.engine.filters.Filter;
import tickets.Ticket;
import users.Role;

/**
 * This filter determines if a ticket is available for assignment to a developer.
 * Checks the seniority, expertise and whether the ticket is in the same milestone.
 */
public final class AvailableForAssignmentFilter extends BasicFilter<Ticket> {
    public AvailableForAssignmentFilter() {
        allowedUsers.add(Role.DEVELOPER);
        allowedUsers.add(Role.MANAGER);
    }

    @Override
    public boolean check(final Ticket ticket, final CommandInput input,
                         final SearchContext context) {
        // Necessary setting for using the validators
        input.setTicketID(ticket.getId());

        CommandValidator validationChain = new SeniorityCompatibilityValidation();
        validationChain.setNextValidator(new ExpertiseCompatibilityValidation())
                .setNextValidator(new DevInMilestoneValidation());

        String validationError = validationChain.validate(context.getSimulation(), input);

        // Reset
        input.setTicketID(0);

        return validationError == null;
    }
}
