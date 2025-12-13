package simulation;

import factories.TicketFactory;
import factories.UserFactory;
import users.User;
import fileio.UserInput;
import lombok.Getter;
import lombok.Setter;
import tickets.Ticket;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Getter
public final class TicketTrackingSim {
    private List<User> users;
    private List<Ticket> tickets;
    private final UserFactory userFactory;
    private final TicketFactory ticketFactory;
    @Setter
    private Stage stage;
    @Setter
    private String startTime;

    private static final int TESTING_DAYS_ALLOWED = 12;

    public TicketTrackingSim(final ArrayList<UserInput> usersInputList) {
        stage = Stage.TESTING_STAGE;
        userFactory = new UserFactory();
        ticketFactory = new TicketFactory();
        users = new ArrayList<>();
        tickets = new ArrayList<>();

        // Add users
        for (UserInput userInput : usersInputList) {
            users.add(userFactory.create(userInput));
        }
    }

    /**
     * Add a ticket to the list of all tickets created.
     * @param ticket
     */
    public void addTicket(final Ticket ticket) {
        tickets.add(ticket);
    }

    /**
     * Get a ticked by id.
     * @param id
     * @return the ticket
     */
    public Ticket findTicketById(final int id) {
        for (Ticket ticket : tickets) {
            if (ticket.getId() == id) {
                return ticket;
            }
        }
        return null;
    }

    /**
     * Get a user by name.
     * @param name
     * @return a user
     */
    public User findUserByName(final String name) {
        for (User user : users) {
            if (user.getUsername().equals(name)) {
                return user;
            }
        }
        return null;
    }

    /**
     * The project enters to the next phase.
     */
    private void setNextStage() {
        switch (stage) {
            case TESTING_STAGE -> stage = Stage.IMPROVING_STAGE;
            case IMPROVING_STAGE -> stage = Stage.CHECKING_STAGE;
            default -> stage = Stage.STOPAPP_STAGE;
        }
    }

    /**
     * Check the current time and move the project
     * to the next phase if it's necessary.
     * @param currentTime
     */
    public void updateTime(final String currentTime) {
        LocalDate startedDay = LocalDate.parse(startTime);
        LocalDate now = LocalDate.parse(currentTime);
        int daysBetween = (int) ChronoUnit.DAYS.between(startedDay, now) + 1;
        if (daysBetween >= TESTING_DAYS_ALLOWED) {
            setNextStage();
        }
    }
}
