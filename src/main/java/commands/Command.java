package commands;

import users.Role;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import commands.validators.CommandValidator;
import fileio.CommandInput;
import simulation.TicketTrackingSim;

import java.util.ArrayList;
import java.util.List;

public abstract class Command {
    protected CommandValidator validationChain;
    protected final ObjectMapper mapper;
    protected List<Role> allowedUsers;

    Command(final ObjectMapper mapper) {
        allowedUsers = new ArrayList<>();
        setAllowedUsers();
        setValidationChain();
        this.mapper = mapper;
    }

    /**
     * Every command should have a list of
     * the user types that can execute it.
     */
    protected abstract void setAllowedUsers();

    /**
     * Every command should have a set of rules
     * that allow it to run.
     */
    protected abstract void setValidationChain();

    /**
     * Execute the command.
     */
    public abstract ObjectNode execute(TicketTrackingSim simulation, CommandInput input);

    /**
     * This command minimizes the effort required to add the common fields
     * to every command's output.
     * @param input
     * @return
     */
    protected final ObjectNode createOutputWithDefaultDetails(final CommandInput input) {
        return mapper.createObjectNode()
                .put("command", input.getCommand())
                .put("username", input.getUsername())
                .put("timestamp", input.getTimestamp());
    }
}
