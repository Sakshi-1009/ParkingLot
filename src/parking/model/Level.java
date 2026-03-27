package parking.model;

import parking.enums.SlotType;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a single floor / level inside the parking structure.
 */
public class Level {

    private final int floorNumber;
    private final List<ParkingSlot> parkingSlots;

    public Level(int floorNumber, List<ParkingSlot> parkingSlots) {
        this.floorNumber = floorNumber;
        this.parkingSlots = parkingSlots;
    }

    public int getLevelId() {
        return floorNumber;
    }

    public List<ParkingSlot> getSlots() {
        return parkingSlots;
    }

    /**
     * Filters and returns only the unoccupied slots of the given type on this level.
     */
    public List<ParkingSlot> getAvailableSlots(SlotType type) {
        return parkingSlots.stream()
                .filter(bay -> bay.getSlotType() == type && !bay.isOccupied())
                .collect(Collectors.toList());
    }
}
