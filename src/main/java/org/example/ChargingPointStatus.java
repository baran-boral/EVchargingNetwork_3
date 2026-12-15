package org.example;

/**
 * Status of a Charging Point: Available, Occupied or Out of Order.
 */
public enum ChargingPointStatus {
    AVAILABLE("Available"),
    OCCUPIED("Occupied"),
    OUT_OF_ORDER("Out of Order");

    private final String label;

    ChargingPointStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    /**
     * Converts a label as written in the feature files (e.g. "Out of Order") into the enum value.
     */
    public static ChargingPointStatus fromLabel(String label) {
        for (ChargingPointStatus status : values()) {
            if (status.label.equalsIgnoreCase(label)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown Charging Point status: " + label);
    }

    @Override
    public String toString() {
        return label;
    }
}
