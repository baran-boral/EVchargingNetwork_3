package org.example;

import java.util.ArrayList;
import java.util.List;

// TEMP placeholder for Baran's part - do not commit
public class StationManager {

    private final List<Station> stations = new ArrayList<>();

    public Station createStation(String name, String address) {
        Station station = new Station(name, address);
        stations.add(station);
        return station;
    }

    public List<Station> getStations() {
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
