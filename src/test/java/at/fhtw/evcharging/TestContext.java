package at.fhtw.evcharging;

import at.fhtw.evcharging.management.ChargingStationManager;

/**
 * Shared state of one scenario. Cucumber (PicoContainer) creates a new
 * instance per scenario and injects it into all step definition classes.
 */
public class TestContext {

    public final ChargingStationManager chargingStationManager = new ChargingStationManager();

    /** Message of the last rejected action, or null. */
    public String lastErrorMessage;
}
