package at.fhtw.evcharging.model;

/**
 * A Charging Station of the EV Charging Network, identified by its unique name.
 */
public class ChargingStation {

    private final String name;
    private final String location;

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

    @Override
    public String toString() {
        return name + " (" + location + ")";
    }
}
