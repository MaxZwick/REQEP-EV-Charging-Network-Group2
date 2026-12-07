package at.fhtw.evcharging.management;

import at.fhtw.evcharging.model.ChargingMode;
import at.fhtw.evcharging.model.ChargingPoint;
import at.fhtw.evcharging.model.ChargingStation;
import at.fhtw.evcharging.model.OperatingStatus;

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

    /**
     * US2.1: add a Charging Point with a Charging Mode to a Charging Station.
     * The Charging Point ID must be unique in the whole EV Charging Network.
     */
    public ChargingPoint addChargingPoint(String chargingStationName, String chargingPointId, ChargingMode chargingMode) {
        ChargingStation chargingStation = getChargingStation(chargingStationName);
        if (findChargingPoint(chargingPointId) != null) {
            throw new IllegalArgumentException("A Charging Point with the ID '" + chargingPointId + "' already exists.");
        }
        ChargingPoint chargingPoint = new ChargingPoint(chargingPointId, chargingMode);
        chargingStation.addChargingPoint(chargingPoint);
        return chargingPoint;
    }

    /** US2.3: change the Operating Status of a Charging Point, e.g. when it is broken or repaired. */
    public void setOperatingStatus(String chargingPointId, OperatingStatus operatingStatus) {
        getChargingPoint(chargingPointId).setOperatingStatus(operatingStatus);
    }

    public ChargingPoint getChargingPoint(String chargingPointId) {
        ChargingPoint chargingPoint = findChargingPoint(chargingPointId);
        if (chargingPoint == null) {
            throw new IllegalArgumentException("There is no Charging Point with the ID '" + chargingPointId + "'.");
        }
        return chargingPoint;
    }

    private ChargingPoint findChargingPoint(String chargingPointId) {
        for (ChargingStation chargingStation : chargingStations.values()) {
            ChargingPoint chargingPoint = chargingStation.getChargingPoint(chargingPointId);
            if (chargingPoint != null) {
                return chargingPoint;
            }
        }
        return null;
    }
}
