package parking.model;

import parking.enums.SlotType;
import java.util.Map;

/**
 * A single parking bay that can hold one vehicle at a time.
 */
public class ParkingSlot {

    private final String slotId;
    private final SlotType slotType;
    private final Map<String, Integer> gateDistances;
    private boolean occupied;

    public ParkingSlot(String slotId, SlotType slotType, Map<String, Integer> gateDistances) {
        this.slotId = slotId;
        this.slotType = slotType;
        this.gateDistances = gateDistances;
        this.occupied = false;
    }

    /* ---------- state mutators ---------- */

    /** Marks the bay as currently in use. */
    public void occupy() {
        this.occupied = true;
    }

    /** Releases the bay so a new vehicle can use it. */
    public void free() {
        this.occupied = false;
    }

    /* ---------- accessors ---------- */

    public boolean isOccupied() {
        return occupied;
    }

    public String getSlotId() {
        return slotId;
    }

    public SlotType getSlotType() {
        return slotType;
    }

    /**
     * Returns the distance of this bay from the specified gate.
     * If the gate is unknown, Integer.MAX_VALUE is returned as a fallback.
     */
    public int getDistanceFromGate(String gateId) {
        return gateDistances.getOrDefault(gateId, Integer.MAX_VALUE);
    }
}
