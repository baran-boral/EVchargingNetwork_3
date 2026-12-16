package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Management class for Charging Points (Part 1: create, read and set status).
 */
public class ChargingPointManager {

    private final List<ChargingPoint> chargingPoints = new ArrayList<>();

    /**
     * US05 Create Charging Point per Station
     * A Charging Point is always created for one existing Station and its ID must be unique at this Station.
     */
    public ChargingPoint createChargingPoint(Station station, String chargingPointId, ChargingMode chargingMode) {
        // the Station must exist
        if (station == null) {
            throw new IllegalArgumentException("The Station does not exist.");
        }
        // the same ID is not allowed twice at the same Station
        if (getChargingPointById(station, chargingPointId) != null) {
            throw new IllegalArgumentException("The Charging Point " + chargingPointId + " already exists.");
        }
        // the Station keeps its own Charging Points, so the new one is added there
        ChargingPoint chargingPoint = new ChargingPoint(chargingPointId, chargingMode);
        station.addChargingPoint(chargingPoint);
        chargingPoints.add(chargingPoint);
        return chargingPoint;
    }

    /**
     * US06 View Charging Points per Station
     * Returns all Charging Points of the given Station (empty list if it has none).
     */
    public List<ChargingPoint> readChargingPoints(Station station) {
        if (station == null) {
            throw new IllegalArgumentException("The Station does not exist.");
        }
        return station.getChargingPoints();
    }

    /**
     * US07 Set Charging Point Status
     */
    public void setChargingPointStatus(Station station, String chargingPointId, ChargingPointStatus status) {
        if (station == null) {
            throw new IllegalArgumentException("The Station does not exist.");
        }
        ChargingPoint chargingPoint = getChargingPointById(station, chargingPointId);
        if (chargingPoint == null) {
            throw new IllegalArgumentException("The Charging Point " + chargingPointId + " does not exist.");
        }
        if (status == null) {
            throw new IllegalArgumentException("The Charging Point Status must not be empty.");
        }
        if (status == ChargingPointStatus.OCCUPIED) {
            throw new IllegalArgumentException("The Charging Point Status Occupied can only be set by a Charging Session.");
        }
        chargingPoint.setStatus(status);
    }

    // helper for US05 and the tests: searches a Charging Point by its ID at one Station, returns null if there is none
    public ChargingPoint getChargingPointById(Station station, String chargingPointId) {
        for (ChargingPoint chargingPoint : station.getChargingPoints()) {
            if (chargingPoint.getChargingPointId().equals(chargingPointId)) {
                return chargingPoint;
            }
        }
        return null;
    }
}
