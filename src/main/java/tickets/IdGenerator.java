package tickets;

public class IdGenerator {
    private int lastId = 0;

    /**
     * Generate the next id for tickets.
     * @return id
     */
    public int nextId() {
        return lastId++;
    }
}
