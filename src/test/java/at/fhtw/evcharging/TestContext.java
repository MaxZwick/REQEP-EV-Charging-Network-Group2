package at.fhtw.evcharging;

import at.fhtw.evcharging.management.ChargingStationManager;
import at.fhtw.evcharging.management.CustomerManager;
import at.fhtw.evcharging.model.ChargingPoint;
import at.fhtw.evcharging.model.ChargingStation;
import at.fhtw.evcharging.model.Customer;

import java.util.List;

/**
 * Shared state of one scenario. Cucumber (PicoContainer) creates a new
 * instance per scenario and injects it into all step definition classes.
 */
public class TestContext {

    public final ChargingStationManager chargingStationManager = new ChargingStationManager();
    public final CustomerManager customerManager = new CustomerManager();

    /** Result of the last "list Charging Stations" action. */
    public List<ChargingStation> listedChargingStations;

    /** Result of the last "list Charging Points" action. */
    public List<ChargingPoint> listedChargingPoints;

    /** Result of the last "list Customers" action. */
    public List<Customer> listedCustomers;

    /** Message of the last rejected action, or null. */
    public String lastErrorMessage;
}
