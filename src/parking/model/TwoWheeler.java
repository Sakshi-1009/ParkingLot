package parking.model;

import parking.enums.SlotType;
import java.util.List;

/**
 * Represents a two-wheeled vehicle (e.g. motorcycle, scooter).
 * Compatible with all slot sizes.
 */
public class TwoWheeler implements Vehicle {

    private final String id;
    private final String regNumber;

    public TwoWheeler(String id, String regNumber) {
        this.id = id;
        this.regNumber = regNumber;
    }

    @Override
    public String getVehicleId() {
        return id;
    }

    @Override
    public String getRegistrationNumber() {
        return regNumber;
    }

    @Override
    public List<SlotType> getCompatibleSlotTypes() {
        return List.of(SlotType.SMALL, SlotType.MEDIUM, SlotType.LARGE);
    }
}
