package factories;

public interface Factory<I, O> {

    /**
     * Returns an 'O' object using 'I' input
     * @param input
     * @return
     */
    O create(I input);
}
