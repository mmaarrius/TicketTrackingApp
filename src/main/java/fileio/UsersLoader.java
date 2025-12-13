package fileio;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Getter
public class UsersLoader {
    private final ArrayList<UserInput> users;

    public UsersLoader(final String filePath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File file = new File(filePath);
        if (!file.exists()) {
            throw new IOException("Users file not found: " + filePath);
        }

        // The input file is a JSON array of users, so read it as a List<UserInput>
        List<UserInput> loaded = mapper.readValue(file, new TypeReference<>() { });
        this.users = new ArrayList<>(loaded);
    }
}
