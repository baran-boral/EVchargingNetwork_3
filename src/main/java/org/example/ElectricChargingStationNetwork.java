package org.example;

/**
 * EV Charging Network main.
 */
public class ElectricChargingStationNetwork {

    private static final StationManager stationManager = new StationManager();
    private static final ChargingPointManager chargingPointManager = new ChargingPointManager();
    private static final CustomerManager customerManager = new CustomerManager();

    private ElectricChargingStationNetwork() {
    }

    public static void main(String[] args) {
        System.out.println("Welcome to Electric Charging Station Network");

        // US01 Create Station
        stationManager.createStation("Praterstern", "Praterstern 1, 1020 Wien");
        stationManager.createStation("Westbahnhof", "Europaplatz 2, 1150 Wien");
        stationManager.createStation("Hauptbahnhof", "Am Hauptbahnhof 1, 1100 Wien");
        stationManager.createStation("Schwedenplatz", "Schwedenplatz 3, 1010 Wien");
        stationManager.createStation("Karlsplatz", "Karlsplatz 5, 1040 Wien");
        stationManager.createStation("Stephansplatz", "Stephansplatz 2, 1010 Wien");
        stationManager.createStation("Floridsdorf", "Franz-Jonas-Platz 1, 1210 Wien");
        stationManager.createStation("Meidling", "Philadelphiabrücke 1, 1120 Wien");
        stationManager.createStation("Kagran", "Wagramer Straße 94, 1220 Wien");
        stationManager.createStation("Hütteldorf", "Hütteldorfer Straße 130, 1140 Wien");

        // US02 View Stations
        System.out.println();
        System.out.println("Stations:");
        for (Station station : stationManager.readStations()) {
            System.out.println("  " + station);
        }

        // US05 Create Charging Point per Station
        // Westbahnhof gets 2 AC and 1 DC Charging Point
        Station westbahnhof = stationManager.getStationByName("Westbahnhof");
        chargingPointManager.createChargingPoint(westbahnhof, "ST02-CP1", ChargingMode.AC);
        chargingPointManager.createChargingPoint(westbahnhof, "ST02-CP2", ChargingMode.AC);
        chargingPointManager.createChargingPoint(westbahnhof, "ST02-CP3", ChargingMode.DC);

        // US06 View Charging Points per Station
        // prints the Station and below it all of its Charging Points (all of them are Available now)
        System.out.println();
        System.out.println(westbahnhof);
        for (ChargingPoint chargingPoint : chargingPointManager.readChargingPoints(westbahnhof)) {
            System.out.println("  " + chargingPoint);
        }

        // US07 Set Charging Point Status
        chargingPointManager.setChargingPointStatus(westbahnhof, "ST02-CP3", ChargingPointStatus.OUT_OF_ORDER);
        System.out.println();
        System.out.println(westbahnhof);
        for (ChargingPoint chargingPoint : chargingPointManager.readChargingPoints(westbahnhof)) {
            System.out.println("  " + chargingPoint);
        }

        // US14 Create Customer Account
        customerManager.createCustomerAccount("C01", "Anna Huber", "anna.huber@mail.at");
        customerManager.createCustomerAccount("C02", "Lukas Gruber", "lukas.gruber@mail.at");
        customerManager.createCustomerAccount("C03", "Sarah Wagner", "sarah.wagner@mail.at");
        customerManager.createCustomerAccount("C04", "David Bauer", "david.bauer@mail.at");
        customerManager.createCustomerAccount("C05", "Lena Pichler", "lena.pichler@mail.at");
        System.out.println();
        System.out.println("Customer Accounts:");
        for (CustomerAccount customerAccount : customerManager.getCustomerAccounts()) {
            System.out.println("  " + customerAccount);
        }
    

        // US15 View Customer Account
        System.out.println();
        System.out.println("Customer Account C03:");
        System.out.println("  " + customerManager.readCustomerAccount("C03"));
    }
}
