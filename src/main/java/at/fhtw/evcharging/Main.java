package at.fhtw.evcharging;

import at.fhtw.evcharging.management.ChargingStationManager;
import at.fhtw.evcharging.management.CustomerManager;
import at.fhtw.evcharging.model.ChargingMode;
import at.fhtw.evcharging.model.ChargingPoint;
import at.fhtw.evcharging.model.ChargingStation;
import at.fhtw.evcharging.model.Customer;
import at.fhtw.evcharging.model.OperatingStatus;

import java.util.List;
import java.util.Locale;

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

    /** The same 33 Charging Points as in the feature files: Charging Station, ID, Charging Mode. */
    static final String[][] CHARGING_POINTS = {
            {"Vienna Central", "VC-1", "AC"},
            {"Vienna Central", "VC-2", "AC"},
            {"Vienna Central", "VC-3", "DC"},
            {"Vienna Airport", "VA-1", "AC"},
            {"Vienna Airport", "VA-2", "DC"},
            {"Vienna Airport", "VA-3", "DC"},
            {"Vienna Airport", "VA-4", "DC"},
            {"Vienna Airport", "VA-5", "AC"},
            {"Graz Main Square", "GM-1", "AC"},
            {"Graz Main Square", "GM-2", "DC"},
            {"Linz Danube", "LD-1", "AC"},
            {"Linz Danube", "LD-2", "AC"},
            {"Linz Danube", "LD-3", "DC"},
            {"Linz Danube", "LD-4", "DC"},
            {"Salzburg Old Town", "SO-1", "AC"},
            {"Salzburg Old Town", "SO-2", "DC"},
            {"Innsbruck Nordkette", "IN-1", "AC"},
            {"Innsbruck Nordkette", "IN-2", "AC"},
            {"Innsbruck Nordkette", "IN-3", "DC"},
            {"Klagenfurt Lakeside", "KL-1", "AC"},
            {"Klagenfurt Lakeside", "KL-2", "DC"},
            {"Klagenfurt Lakeside", "KL-3", "DC"},
            {"Klagenfurt Lakeside", "KL-4", "AC"},
            {"St. Poelten Center", "SP-1", "AC"},
            {"St. Poelten Center", "SP-2", "DC"},
            {"Bregenz Harbour", "BH-1", "AC"},
            {"Bregenz Harbour", "BH-2", "AC"},
            {"Bregenz Harbour", "BH-3", "DC"},
            {"Bregenz Harbour", "BH-4", "DC"},
            {"Bregenz Harbour", "BH-5", "DC"},
            {"Eisenstadt Palace", "EP-1", "AC"},
            {"Eisenstadt Palace", "EP-2", "DC"},
            {"Eisenstadt Palace", "EP-3", "AC"},
    };

    /** The same 5 Customers as in the feature files: name, email. */
    static final String[][] CUSTOMERS = {
            {"Anna Berger", "anna.berger@example.com"},
            {"Felix Huber", "felix.huber@example.com"},
            {"Sophie Wagner", "sophie.wagner@example.com"},
            {"David Gruber", "david.gruber@example.com"},
            {"Laura Steiner", "laura.steiner@example.com"},
    };

    private final ChargingStationManager chargingStationManager = new ChargingStationManager();
    private final CustomerManager customerManager = new CustomerManager();

    public static void main(String[] args) {
        Main main = new Main();
        main.demoCreateChargingStations();
        main.demoListChargingStations();
        main.demoAddChargingPoints();
        main.demoListChargingPoints();
        main.demoChangeOperatingStatus();
        main.demoRegisterCustomers();
        main.demoListCustomers();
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

    /** US2.1: the Owner adds Charging Points with Charging Mode AC or DC. */
    void demoAddChargingPoints() {
        printHeader("US2.1 Add Charging Point with Charging Mode");
        for (String[] point : CHARGING_POINTS) {
            ChargingPoint added = chargingStationManager.addChargingPoint(point[0], point[1], ChargingMode.valueOf(point[2]));
            System.out.println("Added to " + point[0] + ": " + added);
        }
        try {
            chargingStationManager.addChargingPoint("Vienna Airport", "VA-6", ChargingMode.DC);
        } catch (IllegalStateException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }

    /** US2.2: the Owner sees all Charging Points of each Charging Station. */
    void demoListChargingPoints() {
        printHeader("US2.2 List Charging Points of a Charging Station");
        for (ChargingStation chargingStation : chargingStationManager.getChargingStations()) {
            List<ChargingPoint> chargingPoints = chargingStation.getChargingPoints();
            System.out.println(chargingStation.getName() + " has " + chargingPoints.size() + " Charging Points: " + chargingPoints);
        }
    }

    /** US2.3: the Owner changes the Operating Status when a Charging Point breaks and when it is repaired. */
    void demoChangeOperatingStatus() {
        printHeader("US2.3 Change Operating Status of a Charging Point");
        ChargingStation viennaCentral = chargingStationManager.getChargingStation("Vienna Central");
        chargingStationManager.setOperatingStatus("VC-2", OperatingStatus.OUT_OF_ORDER);
        System.out.println("VC-2 is broken: " + viennaCentral.getChargingPoints());
        System.out.println("Available at Vienna Central: " + viennaCentral.getAvailableChargingPoints().size());
        chargingStationManager.setOperatingStatus("VC-2", OperatingStatus.AVAILABLE);
        System.out.println("VC-2 is repaired: " + viennaCentral.getChargingPoints());
        System.out.println("Available at Vienna Central: " + viennaCentral.getAvailableChargingPoints().size());
    }

    /** US7.1: Customers register with personal data and get an own Customer Account. */
    void demoRegisterCustomers() {
        printHeader("US7.1 Register with personal data");
        for (String[] data : CUSTOMERS) {
            Customer customer = customerManager.registerCustomer(data[0], data[1]);
            System.out.printf(Locale.ROOT, "Registered: %s, Balance %.2f EUR%n", customer, customer.getCustomerAccount().getBalance());
        }
        try {
            customerManager.registerCustomer("Max Muster", "max.muster.example.com");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }

    /** US5.1: the Owner sees all registered Customers. */
    void demoListCustomers() {
        printHeader("US5.1 List registered Customers");
        List<Customer> customers = customerManager.getCustomers();
        System.out.println("The EV Charging Network has " + customers.size() + " registered Customers:");
        for (Customer customer : customers) {
            System.out.println("- " + customer);
        }
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
