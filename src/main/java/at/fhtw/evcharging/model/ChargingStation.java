package at.fhtw.evcharging.model;

import java.util.ArrayList;
import java.util.List;

/**
 * A Charging Station of the EV Charging Network, identified by its unique name.
 * It has up to {@value #MAX_CHARGING_POINTS} Charging Points.
 */
public class ChargingStation {

    public static final int MAX_CHARGING_POINTS = 5;

    private final String name;
    private final String location;
    private final List<ChargingPoint> chargingPoints = new ArrayList<>();

    public ChargingStation(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    /** US2.1: add a Charging Point to this Charging Station. */
    public void addChargingPoint(ChargingPoint chargingPoint) {
        if (chargingPoints.size() >= MAX_CHARGING_POINTS) {
            throw new IllegalStateException("The Charging Station '" + name + "' already has "
                    + MAX_CHARGING_POINTS + " Charging Points.");
        }
        chargingPoints.add(chargingPoint);
    }

    public ChargingPoint getChargingPoint(String chargingPointId) {
        return chargingPoints.stream()
                .filter(chargingPoint -> chargingPoint.getChargingPointId().equals(chargingPointId))
                .findFirst()
                .orElse(null);
    }

    /** US2.2: all Charging Points of this Charging Station in the order they were added. */
    public List<ChargingPoint> getChargingPoints() {
        return new ArrayList<>(chargingPoints);
    }

    /** Charging Points that Customers can use right now (Operating Status AVAILABLE). */
    public List<ChargingPoint> getAvailableChargingPoints() {
        return chargingPoints.stream().filter(ChargingPoint::isAvailable).toList();
    }

    @Override
    public String toString() {
        return name + " (" + location + ")";
    }
}
