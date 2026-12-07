package at.fhtw.evcharging;

import at.fhtw.evcharging.management.ChargingStationManager;
import at.fhtw.evcharging.model.ChargingStation;

import java.util.List;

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
        main.demoListChargingStations();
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

    /** US1.2: the Owner lists all Charging Stations. */
    void demoListChargingStations() {
        printHeader("US1.2 List Charging Stations");
        List<ChargingStation> chargingStations = chargingStationManager.getChargingStations();
        System.out.println("The EV Charging Network has " + chargingStations.size() + " Charging Stations:");
        for (ChargingStation chargingStation : chargingStations) {
            System.out.println("- " + chargingStation);
        }
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
