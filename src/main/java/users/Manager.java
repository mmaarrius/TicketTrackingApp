package users;


import lombok.Getter;
import users.behaviors.ManagerStrategy;
import java.util.ArrayList;
import java.util.List;

@Getter
public final class Manager extends User {
    private String hireDate;
    private List<String> subordinates;
    private List<Integer> milestones;


    public Manager(final String username, final String email, final Role role,
                   final String hireDate, final List<String> subordinates) {
        super(username, email, role);
        this.hireDate = hireDate;
        this.subordinates = subordinates;
        userStrategy = new ManagerStrategy();
        milestones = new ArrayList<>();
    }
}
