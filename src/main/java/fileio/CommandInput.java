package fileio;

import lombok.Getter;

import java.util.List;

@Getter
public class CommandInput {
    private String command;
    private String username;
    private String timestamp;
    private TicketInput params;
    private String name;
    private String dueDate;
    private List<String> blockingFor;
    private List<Integer> tickets;
    private List<String> assignedDevs;

}
