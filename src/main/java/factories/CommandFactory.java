package factories;

import com.fasterxml.jackson.databind.ObjectMapper;
import commands.Command;
import commands.ViewTicketsCmd;
import commands.ReportTicketCmd;
import commands.DefaultCmd;
import commands.LostInvestorsCmd;

public final class CommandFactory implements Factory<String, Command> {
    private ObjectMapper mapper;

    public CommandFactory() {
        mapper = new ObjectMapper();
    }

    @Override
    public Command create(final String command) {
        return switch (command) {
            case "reportTicket" -> new ReportTicketCmd(mapper);
            case "viewTickets" -> new ViewTicketsCmd(mapper);
            case "lostInvestors" -> new LostInvestorsCmd(mapper);
            default -> new DefaultCmd(mapper);
        };
    }
}
