package parking.service;

import parking.enums.SlotType;
import parking.model.Level;
import parking.model.ParkingSlot;
import parking.model.Vehicle;

import java.util.List;

/**
 * Strategy interface for assigning a parking bay to an incoming vehicle.
 */
public interface SlotAllocator {

    /**
     * Finds and reserves a suitable slot, or returns {@code null} if none is available.
     */
    ParkingSlot allocate(List<Level> levels, Vehicle vehicle,
                         SlotType requestedSlotType, String gateId);
}
