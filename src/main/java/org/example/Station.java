package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * A Station has a name and an address and holds its Charging Points.
 */
public class Station {

    private final String name;
    private final String address;
    private final List<ChargingPoint> chargingPoints = new ArrayList<>();

    public Station(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void addChargingPoint(ChargingPoint chargingPoint) {
        chargingPoints.add(chargingPoint);
    }

    public List<ChargingPoint> getChargingPoints() {
        return chargingPoints;
    }

    @Override
    public String toString() {
        return "Station " + name + " | Address: " + address;
    }
}
