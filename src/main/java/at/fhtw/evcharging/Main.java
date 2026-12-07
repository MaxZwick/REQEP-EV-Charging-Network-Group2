package at.fhtw.evcharging;

import at.fhtw.evcharging.management.ChargingStationManager;
import at.fhtw.evcharging.model.ChargingStation;

/**
 * Demo program: shows the business logic of the EV Charging Network
 * independently of the Cucumber step definitions.
 */
public class Main {

    /** The same 10 Charging Stations as in the feature files: name, location. */
    static final String[][] CHARGING_STATIONS = {
            {"Vienna Central", "Vienna, Karlsplatz 1"},
            {"Vienna Airport", "Schwechat, Airport Parking P4"},
            {"Graz Main Square", "Graz, Hauptplatz 5"},
            {"Linz Danube", "Linz, Donaulaende 10"},
            {"Salzburg Old Town", "Salzburg, Mirabellplatz 2"},
            {"Innsbruck Nordkette", "Innsbruck, Rennweg 3"},
            {"Klagenfurt Lakeside", "Klagenfurt, Lakeside Park 3"},
            {"St. Poelten Center", "St. Poelten, Rathausplatz 1"},
            {"Bregenz Harbour", "Bregenz, Seestrasse 4"},
            {"Eisenstadt Palace", "Eisenstadt, Esterhazyplatz 1"},
    };

    private final ChargingStationManager chargingStationManager = new ChargingStationManager();

    public static void main(String[] args) {
        Main main = new Main();
        main.demoCreateChargingStations();
    }

    /** US1.1: the Owner creates Charging Stations. */
    void demoCreateChargingStations() {
        printHeader("US1.1 Create Charging Station");
        for (String[] station : CHARGING_STATIONS) {
            ChargingStation created = chargingStationManager.createChargingStation(station[0], station[1]);
            System.out.println("Created: " + created);
        }
        try {
            chargingStationManager.createChargingStation("Vienna Central", "Vienna, Praterstern 1");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
