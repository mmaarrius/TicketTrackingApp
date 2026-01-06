package simulation.functionalities.notify;

public interface Subject {
    /**
     * Adds observer to the pool for sending notifications.
     * @param o
     */
    void addObserver(Observer o);

    /**
     * Remove the observer.
     * @param o
     */
    void removeObserver(Observer o);

    /**
     * Sends notifications to all the subscribers.
     * @param status
     */
    void notify(String status);
}
