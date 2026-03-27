package parking.model;

import java.time.LocalDateTime;

/**
 * Represents the invoice generated when a vehicle exits the facility.
 */
public class Bill {

    private final ParkingTicket ticket;
    private final LocalDateTime departureTime;
    private final double hoursParked;
    private final double chargedAmount;

    public Bill(ParkingTicket ticket, LocalDateTime departureTime,
                double hoursParked, double chargedAmount) {
        this.ticket = ticket;
        this.departureTime = departureTime;
        this.hoursParked = hoursParked;
        this.chargedAmount = chargedAmount;
    }

    public ParkingTicket getTicket() {
        return ticket;
    }

    public LocalDateTime getExitTime() {
        return departureTime;
    }

    public double getDurationHours() {
        return hoursParked;
    }

    public double getTotalAmount() {
        return chargedAmount;
    }

    @Override
    public String toString() {
        return String.format(
                "Bill{ticketId=%s, vehicle=%s, slotId=%s, slotType=%s, duration=%.2fh, amount=%.2f}",
                ticket.getTicketId(),
                ticket.getVehicle().getRegistrationNumber(),
                ticket.getSlot().getSlotId(),
                ticket.getSlotType(),
                hoursParked,
                chargedAmount);
    }
}
