package reports;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import simulation.TicketTrackingSim;

public interface Report {
    /**
     * Generates the report.
     * @param simulation
     */
    void generate(TicketTrackingSim simulation);

    /**
     * View the report in json format.
     * @param mapper
     * @return
     */
    ObjectNode toJSON(ObjectMapper mapper);
}
