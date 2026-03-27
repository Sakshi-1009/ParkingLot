package parking;

import parking.enums.SlotType;
import parking.model.*;
import parking.pricing.RateConfig;
import parking.service.SlotAllocator;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Façade that ties together levels, gates, pricing and slot-allocation
 * to provide a simple API for the parking facility.
 */
public class ParkingLot {

    private final List<Level> floors;
    private final List<EntryGate> entryGates;
    private final RateConfig pricing;
    private final SlotAllocator slotAllocator;

    public ParkingLot(List<Level> floors, List<EntryGate> entryGates,
                      RateConfig pricing, SlotAllocator slotAllocator) {
        this.floors = floors;
        this.entryGates = entryGates;
        this.pricing = pricing;
        this.slotAllocator = slotAllocator;
    }

    /**
     * Attempts to park the given vehicle. Throws if no bay is available.
     */
    public ParkingTicket park(Vehicle vehicle, LocalDateTime entryTime,
                              SlotType requestedType, String gateId) {

        ParkingSlot bay = slotAllocator.allocate(floors, vehicle, requestedType, gateId);

        if (bay == null) {
            throw new IllegalStateException(
                    "No available slot for vehicle: " + vehicle.getRegistrationNumber());
        }

        return new ParkingTicket(vehicle, bay, entryTime);
    }

    /**
     * Processes a vehicle exit: computes duration, calculates charges, and
     * frees the parking bay.
     */
    public Bill exit(ParkingTicket ticket, LocalDateTime exitTime) {
        long totalMinutes = ChronoUnit.MINUTES.between(ticket.getEntryTime(), exitTime);
        double billedHours = Math.ceil(totalMinutes / 60.0);
        double totalCharge = pricing.getRate(ticket.getSlotType()) * billedHours;

        ticket.getSlot().free();

        return new Bill(ticket, exitTime, billedHours, totalCharge);
    }

    /**
     * Returns the count of unoccupied bays grouped by slot type.
     */
    public Map<SlotType, Long> status() {
        return floors.stream()
                .flatMap(floor -> floor.getSlots().stream())
                .filter(bay -> !bay.isOccupied())
                .collect(Collectors.groupingBy(ParkingSlot::getSlotType, Collectors.counting()));
    }
}
