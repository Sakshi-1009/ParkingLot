package parking.model;

/**
 * Represents a physical entry point into the parking facility.
 */
public class EntryGate {

    private final String gateIdentifier;

    public EntryGate(String gateIdentifier) {
        this.gateIdentifier = gateIdentifier;
    }

    /** Returns the unique identifier for this gate. */
    public String getGateId() {
        return gateIdentifier;
    }
}
