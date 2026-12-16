package org.example;

/**
 * Status of a Charging Point: Available, Occupied or Out of Order.
 */
public enum ChargingPointStatus {
    // each status has a readable label that is used in the feature files and in toString()
    AVAILABLE("Available"),
    OCCUPIED("Occupied"),
    OUT_OF_ORDER("Out of Order");

    // text shown to the user, e.g. "Out of Order" instead of OUT_OF_ORDER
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
        // compare the text with every status, upper and lower case do not matter
        for (ChargingPointStatus status : values()) {
            if (status.label.equalsIgnoreCase(label)) {
                return status;
            }
        }
        // no status matches the text
        throw new IllegalArgumentException("Unknown Charging Point status: " + label);
    }

    // print the label (e.g. "Out of Order") instead of the enum name
    @Override
    public String toString() {
        return label;
    }
}
