package org.example;

/**
 * A Charging Point belongs to exactly one Station and charges in AC or DC Charging Mode.
 * A new Charging Point is Available.
 */
public class ChargingPoint {

    // the ID never changes after the Charging Point is created, e.g. "ST02-CP1" (station 2, point 1)
    private final String chargingPointId;
    // AC or DC, fixed when the Charging Point is created
    private final ChargingMode chargingMode;
    private ChargingPointStatus status;

    // every new Charging Point starts as Available
    public ChargingPoint(String chargingPointId, ChargingMode chargingMode) {
        this.chargingPointId = chargingPointId;
        this.chargingMode = chargingMode;
        this.status = ChargingPointStatus.AVAILABLE;
    }

    public String getChargingPointId() {
        return chargingPointId;
    }

    public ChargingMode getChargingMode() {
        return chargingMode;
    }

    public ChargingPointStatus getStatus() {
        return status;
    }

    public void setStatus(ChargingPointStatus status) {
        this.status = status;
    }

    // one-line text for the main program, e.g. "Charging Point ST02-CP1 | Charging Mode: AC | Status: Available"
    @Override
    public String toString() {
        return "Charging Point " + chargingPointId
                + " | Charging Mode: " + chargingMode
                + " | Status: " + status;
    }
}
