package tickets.attributes;

import lombok.Getter;

public enum CustomerDemand {
    LOW(1),
    MEDIUM(3),
    HIGH(6),
    VERY_HIGH(10);

    @Getter
    private final int value;

    CustomerDemand(final int value) {
        this.value = value;
    }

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
