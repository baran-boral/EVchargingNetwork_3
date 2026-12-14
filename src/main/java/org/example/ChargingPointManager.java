package org.example;

import java.util.List;

/**
 * Management class for Charging Points (Part 1: create and read).
 */
public class ChargingPointManager {

    /**
     * US05 Create Charging Point per Station
     */
    public ChargingPoint createChargingPoint(Station station, String chargingPointId, ChargingMode chargingMode) {
        if (station == null) {
            throw new IllegalArgumentException("The Station does not exist.");
        }
        if (getChargingPointById(station, chargingPointId) != null) {
            throw new IllegalArgumentException("The Charging Point " + chargingPointId + " already exists.");
        }
        ChargingPoint chargingPoint = new ChargingPoint(chargingPointId, chargingMode);
        station.addChargingPoint(chargingPoint);
        return chargingPoint;
    }

    /**
     * US06 View Charging Points per Station
     */
    public List<ChargingPoint> getChargingPoints(Station station) {
        if (station == null) {
            throw new IllegalArgumentException("The Station does not exist.");
        }
        return station.getChargingPoints();
    }

    public ChargingPoint getChargingPointById(Station station, String chargingPointId) {
        for (ChargingPoint chargingPoint : station.getChargingPoints()) {
            if (chargingPoint.getChargingPointId().equals(chargingPointId)) {
                return chargingPoint;
            }
        }
        return null;
    }
}
