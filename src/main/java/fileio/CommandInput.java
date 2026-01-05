package fileio;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CommandInput {
    private String command;
    private String username;
    private String timestamp;
    private TicketInput params;
    private String name;
    private String dueDate;
    private String[] blockingFor;
    private Integer[] tickets;
    private String[] assignedDevs;
    private int ticketID;
    private String comment;

    private FilterInput filters;
}
