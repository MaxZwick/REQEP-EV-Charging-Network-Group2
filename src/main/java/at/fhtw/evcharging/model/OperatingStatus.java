package at.fhtw.evcharging.model;

/** Operating Status of a Charging Point. */
public enum OperatingStatus {
    /** Free and working: a Customer can start charging. */
    AVAILABLE,
    /** A Charging Session is running. */
    OCCUPIED,
    /** Broken or in maintenance: cannot be used. */
    OUT_OF_ORDER
}
