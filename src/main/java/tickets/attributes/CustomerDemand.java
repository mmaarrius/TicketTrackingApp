package tickets.attributes;

public enum CustomerDemand {
    LOW,
    MEDIUM,
    HIGH,
    VERY_HIGH;

    /**
     * Get a new customer demand value based on the specified type string.
     * @param type
     * @return CustomerDemand
     */
    public static CustomerDemand createDemand(final String type) {
        try {
            return CustomerDemand.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return CustomerDemand.LOW;
        }
    }
}
