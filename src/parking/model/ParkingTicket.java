package parking.model;

import parking.enums.SlotType;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * An immutable record that is generated when a vehicle is parked.
 */
public class ParkingTicket {

    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSlot assignedSlot;
    private final SlotType assignedSlotType;
    private final LocalDateTime entryTimestamp;

    public ParkingTicket(Vehicle vehicle, ParkingSlot assignedSlot, LocalDateTime entryTimestamp) {
        this.ticketId = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.assignedSlot = assignedSlot;
        this.assignedSlotType = assignedSlot.getSlotType();
        this.entryTimestamp = entryTimestamp;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSlot getSlot() {
        return assignedSlot;
    }

    public SlotType getSlotType() {
        return assignedSlotType;
    }

    public LocalDateTime getEntryTime() {
        return entryTimestamp;
    }
}
