package parking.model;

import parking.enums.SlotType;
import java.util.List;

/**
 * Represents a four-wheeled car.
 * Can park in MEDIUM or LARGE bays.
 */
public class Car implements Vehicle {

    private final String id;
    private final String regNumber;

    public Car(String id, String regNumber) {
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
        return List.of(SlotType.MEDIUM, SlotType.LARGE);
    }
}
