package parking.model;

import parking.enums.SlotType;
import java.util.List;

/**
 * Represents a large bus / heavy vehicle.
 * Only compatible with LARGE parking bays.
 */
public class Bus implements Vehicle {

    private final String id;
    private final String regNumber;

    public Bus(String id, String regNumber) {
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
        return List.of(SlotType.LARGE);
    }
}
