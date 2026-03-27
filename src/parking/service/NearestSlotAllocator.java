package parking.service;

import parking.enums.SlotType;
import parking.model.Level;
import parking.model.ParkingSlot;
import parking.model.Vehicle;

import java.util.*;

/**
 * Allocation strategy that always picks the nearest available bay
 * relative to the gate through which the vehicle entered.
 */
public class NearestSlotAllocator implements SlotAllocator {

    // Pre-sorted sets of slots keyed by gate identifier
    private final Map<String, TreeSet<ParkingSlot>> sortedSlotsByGate;

    public NearestSlotAllocator(List<Level> floors, List<String> gateIds) {
        sortedSlotsByGate = new HashMap<>();

        for (String gate : gateIds) {
            TreeSet<ParkingSlot> orderedSet = new TreeSet<>(
                    Comparator.comparingInt((ParkingSlot bay) -> bay.getDistanceFromGate(gate))
                              .thenComparing(ParkingSlot::getSlotId));

            for (Level floor : floors) {
                orderedSet.addAll(floor.getSlots());
            }
            sortedSlotsByGate.put(gate, orderedSet);
        }
    }

    @Override
    public ParkingSlot allocate(List<Level> levels, Vehicle vehicle,
                                SlotType requestedSlotType, String gateId) {

        List<SlotType> candidateTypes = resolveTypePriority(vehicle, requestedSlotType);

        TreeSet<ParkingSlot> orderedSet = sortedSlotsByGate.get(gateId);
        if (orderedSet == null) {
            return null;
        }

        for (SlotType category : candidateTypes) {
            for (ParkingSlot bay : orderedSet) {
                if (bay.getSlotType() == category && !bay.isOccupied()) {
                    bay.occupy();
                    return bay;
                }
            }
        }
        return null;
    }

    /* ---- helper ---- */

    /**
     * Builds an ordered list of slot types to try, giving preference to the
     * explicitly requested type when it is compatible with the vehicle.
     */
    private List<SlotType> resolveTypePriority(Vehicle vehicle, SlotType requested) {
        List<SlotType> compatible = vehicle.getCompatibleSlotTypes();

        if (requested == null || !compatible.contains(requested)) {
            return compatible;
        }

        List<SlotType> ordered = new ArrayList<>();
        ordered.add(requested);
        for (SlotType candidate : compatible) {
            if (candidate != requested) {
                ordered.add(candidate);
            }
        }
        return ordered;
    }
}
