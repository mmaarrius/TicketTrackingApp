package fileio;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

@Getter
public class CommandsLoader {
    private final ArrayList<CommandInput> commands;

    public CommandsLoader(final String filePath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        commands = mapper.readValue(new File(filePath), new TypeReference<>() {});
    }
}
