package at.fhtw.evcharging.management;

import at.fhtw.evcharging.model.ChargingStation;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages all Charging Stations of the EV Charging Network (Owner view).
 */
public class ChargingStationManager {

    private final Map<String, ChargingStation> chargingStations = new LinkedHashMap<>();

    /** US1.1: create a new Charging Station with a name and a location. */
    public ChargingStation createChargingStation(String name, String location) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The name of a Charging Station must not be empty.");
        }
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("The location of a Charging Station must not be empty.");
        }
        if (chargingStations.containsKey(name)) {
            throw new IllegalArgumentException("A Charging Station with the name '" + name + "' already exists.");
        }
        ChargingStation chargingStation = new ChargingStation(name, location);
        chargingStations.put(name, chargingStation);
        return chargingStation;
    }

    public ChargingStation getChargingStation(String name) {
        ChargingStation chargingStation = chargingStations.get(name);
        if (chargingStation == null) {
            throw new IllegalArgumentException("There is no Charging Station with the name '" + name + "'.");
        }
        return chargingStation;
    }

    /** US1.2: list all Charging Stations in the order they were created. */
    public List<ChargingStation> getChargingStations() {
        return new ArrayList<>(chargingStations.values());
    }
}
