package org.example;

/**
 * A Charging Point belongs to exactly one Station and charges in AC or DC Charging Mode.
 * A new Charging Point is Available.
 */
public class ChargingPoint {

    private final String chargingPointId;
    private final ChargingMode chargingMode;
    private ChargingPointStatus status;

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

    @Override
    public String toString() {
        return "Charging Point " + chargingPointId
                + " | Charging Mode: " + chargingMode
                + " | Status: " + status;
    }
}
