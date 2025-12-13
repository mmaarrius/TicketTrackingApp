package fileio;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Getter
public class CommandsLoader {
    private final ArrayList<CommandInput> commands;

    public CommandsLoader(final String filePath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        try {
            List<CommandInput> loaded = mapper.readValue(
                    new File(filePath),
                    new TypeReference<List<CommandInput>>() { }
            );

            this.commands = new ArrayList<>(loaded);
        } catch (IOException e) {
            System.err.println("Error loading commands from: " + filePath);
            System.err.println("File exists: " + new File(filePath).exists());
            e.printStackTrace();
            throw e;
        }
    }
}
