package org.example;

/**
 * EV Charging Network main.
 */
public class ElectricChargingStationNetwork {

    private ElectricChargingStationNetwork() {
    }

    public static void main(String[] args) {
        System.out.println("Welcome to Electric Charging Station Network");

        StationManager stationManager = new StationManager();
        stationManager.createStation("Praterstern", "Praterstern 1, 1020 Wien");
        stationManager.createStation("Westbahnhof", "Europaplatz 2, 1150 Wien");

        // US05 Create Charging Point per Station
        ChargingPointManager chargingPointManager = new ChargingPointManager();
        Station westbahnhof = stationManager.getStationByName("Westbahnhof");
        chargingPointManager.createChargingPoint(westbahnhof, "ST02-CP1", ChargingMode.AC);
        chargingPointManager.createChargingPoint(westbahnhof, "ST02-CP2", ChargingMode.AC);
        chargingPointManager.createChargingPoint(westbahnhof, "ST02-CP3", ChargingMode.DC);

        // US06 View Charging Points per Station
        System.out.println();
        System.out.println(westbahnhof);
        for (ChargingPoint chargingPoint : chargingPointManager.getChargingPoints(westbahnhof)) {
            System.out.println("  " + chargingPoint);
        }
    }
}
