package parking.model;

import parking.enums.SlotType;
import java.util.List;

/**
 * Contract for any vehicle that can be parked in the system.
 */
public interface Vehicle {

    /** Unique identifier assigned to the vehicle entity. */
    String getVehicleId();

    /** Official licence-plate / registration number. */
    String getRegistrationNumber();

    /** Slot sizes this vehicle is eligible to park in. */
    List<SlotType> getCompatibleSlotTypes();
}
