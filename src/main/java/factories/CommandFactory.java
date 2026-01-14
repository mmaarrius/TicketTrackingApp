package factories;

import com.fasterxml.jackson.databind.ObjectMapper;
import commands.Command;
import commands.DefaultCmd;
import commands.GenerateAppStabilityReportCmd;
import commands.StartTestingPhaseCmd;
import commands.UndoAssignTicketCmd;
import commands.UndoChangeStatusCmd;
import commands.ViewMilestonesCmd;
import commands.ReportTicketCmd;
import commands.ViewTicketsCmd;
import commands.LostInvestorsCmd;
import commands.CreateMilestoneCmd;
import commands.AssignTicketCmd;
import commands.ViewAssignedTicketsCmd;
import commands.AddCommentCmd;
import commands.UndoAddCommentCmd;
import commands.ChangeStatusCommand;
import commands.ViewTicketHistory;
import commands.SearchCmd;
import commands.ViewNotifications;
import commands.GenerateCustomerImpactReportCmd;
import commands.GenerateTicketRiskReportCmd;
import commands.GenerateResolutionEfficiencyReportCmd;
import commands.GeneratePerformanceReportCmd;


public final class CommandFactory implements Factory<String, Command> {
    private final ObjectMapper mapper;

    public CommandFactory() {
        mapper = new ObjectMapper();
    }

    @Override
    public Command create(final String command) {
        return switch (command) {
            case "startTestingPhase" -> new StartTestingPhaseCmd(mapper);
            case "reportTicket" -> new ReportTicketCmd(mapper);
            case "viewTickets" -> new ViewTicketsCmd(mapper);
            case "lostInvestors" -> new LostInvestorsCmd(mapper);
            case "createMilestone" -> new CreateMilestoneCmd(mapper);
            case "viewMilestones" -> new ViewMilestonesCmd(mapper);
            case "assignTicket" -> new AssignTicketCmd(mapper);
            case "viewAssignedTickets" -> new ViewAssignedTicketsCmd(mapper);
            case "undoAssignTicket" -> new UndoAssignTicketCmd(mapper);
            case "addComment" -> new AddCommentCmd(mapper);
            case "undoAddComment" -> new UndoAddCommentCmd(mapper);
            case "changeStatus" -> new ChangeStatusCommand(mapper);
            case "viewTicketHistory" -> new ViewTicketHistory(mapper);
            case "undoChangeStatus" -> new UndoChangeStatusCmd(mapper);
            case "search" -> new SearchCmd(mapper);
            case "viewNotifications" -> new ViewNotifications(mapper);
            case "generateCustomerImpactReport" -> new GenerateCustomerImpactReportCmd(mapper);
            case "generateTicketRiskReport" -> new GenerateTicketRiskReportCmd(mapper);
            case "generateResolutionEfficiencyReport" ->
                    new GenerateResolutionEfficiencyReportCmd(mapper);
            case "appStabilityReport" -> new GenerateAppStabilityReportCmd(mapper);
            case "generatePerformanceReport" -> new GeneratePerformanceReportCmd(mapper);
            default -> new DefaultCmd(mapper);
        };
    }
}
