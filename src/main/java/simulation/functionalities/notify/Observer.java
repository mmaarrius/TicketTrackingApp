package simulation.functionalities.notify;

public interface Observer {
    /**
     * Notifies the observer.
     * @param status
     */
    void update(String status);

    /**
     * Clears all the notifications.
     */
    void clearNotifications();
}
