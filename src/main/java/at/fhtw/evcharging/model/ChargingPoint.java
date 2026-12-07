package at.fhtw.evcharging.model;

/**
 * A Charging Point of a Charging Station. A new Charging Point is AVAILABLE.
 */
public class ChargingPoint {

    private final String chargingPointId;
    private final ChargingMode chargingMode;
    private OperatingStatus operatingStatus = OperatingStatus.AVAILABLE;

    public ChargingPoint(String chargingPointId, ChargingMode chargingMode) {
        this.chargingPointId = chargingPointId;
        this.chargingMode = chargingMode;
    }

    public String getChargingPointId() {
        return chargingPointId;
    }

    public ChargingMode getChargingMode() {
        return chargingMode;
    }

    public OperatingStatus getOperatingStatus() {
        return operatingStatus;
    }

    public void setOperatingStatus(OperatingStatus operatingStatus) {
        this.operatingStatus = operatingStatus;
    }

    /** A Charging Point can be used only when it is AVAILABLE. */
    public boolean isAvailable() {
        return operatingStatus == OperatingStatus.AVAILABLE;
    }

    @Override
    public String toString() {
        return chargingPointId + " [" + chargingMode + ", " + operatingStatus + "]";
    }
}
