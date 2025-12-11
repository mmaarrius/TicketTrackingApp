package fileio;

import Users.Role;
import Users.Seniority;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import tickets.attributes.ExpertiseArea;

import java.util.List;

@Data
@NoArgsConstructor
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class UserInput {
    private String username;
    private String email;
    private String role;
    private String hireDate;
    private String expertiseArea;
    private String seniority;
    private List<String> subordinates;
}
