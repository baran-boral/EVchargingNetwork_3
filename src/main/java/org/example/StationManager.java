package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Management class for Stations (Part 1: create and read).
 */
public class StationManager {

    private final List<Station> stations = new ArrayList<>();

    /**
     * US01 Create Station
     */
    public Station createStation(String name, String address) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The Station name must not be empty.");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("The Station address must not be empty.");
        }
        if (getStationByName(name) != null) {
            throw new IllegalArgumentException("The Station " + name + " already exists.");
        }
        Station station = new Station(name, address);
        stations.add(station);
        return station;
    }

    /**
     * US02 View Stations
     */
    public List<Station> readStations() {
        return stations;
    }

    public Station getStationByName(String name) {
        for (Station station : stations) {
            if (station.getName().equals(name)) {
                return station;
            }
        }
        return null;
    }
}
