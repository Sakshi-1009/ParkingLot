package parking;

import parking.enums.SlotType;
import parking.model.*;
import parking.pricing.RateConfig;
import parking.service.NearestSlotAllocator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Demo driver that sets up a small parking facility and
 * exercises the park / exit workflow.
 */
public class Main {

    public static void main(String[] args) {

        // ── Entry gates ──────────────────────────────────────────
        EntryGate gateNorth = new EntryGate("GATE_A");
        EntryGate gateSouth = new EntryGate("GATE_B");
        List<EntryGate> entryGates = List.of(gateNorth, gateSouth);

        // ── Parking bays ─────────────────────────────────────────
        ParkingSlot s1 = new ParkingSlot("S1", SlotType.SMALL, Map.of("GATE_A", 1, "GATE_B", 5));
        ParkingSlot s2 = new ParkingSlot("S2", SlotType.SMALL, Map.of("GATE_A", 2, "GATE_B", 4));
        ParkingSlot m1 = new ParkingSlot("M1", SlotType.MEDIUM, Map.of("GATE_A", 3, "GATE_B", 3));
        ParkingSlot m2 = new ParkingSlot("M2", SlotType.MEDIUM, Map.of("GATE_A", 4, "GATE_B", 2));
        ParkingSlot l1 = new ParkingSlot("L1", SlotType.LARGE, Map.of("GATE_A", 5, "GATE_B", 1));

        Level floor1 = new Level(1, List.of(s1, s2, m1, m2, l1));
        List<Level> floors = List.of(floor1);

        // ── Hourly pricing ───────────────────────────────────────
        RateConfig pricing = new RateConfig(Map.of(
                SlotType.SMALL, 20.0,
                SlotType.MEDIUM, 40.0,
                SlotType.LARGE, 80.0));

        // ── Slot allocator and lot façade ────────────────────────
        List<String> gateIds = List.of("GATE_A", "GATE_B");
        NearestSlotAllocator allocator = new NearestSlotAllocator(floors, gateIds);
        ParkingLot lot = new ParkingLot(floors, entryGates, pricing, allocator);

        // ── Initial availability ─────────────────────────────────
        System.out.println("=== Availability before parking ===");
        lot.status().forEach((type, count) ->
                System.out.println("  " + type + ": " + count + " slot(s) free"));

        // Park a two-wheeler
        Vehicle bike = new TwoWheeler("V1", "MH-01-AB-1234");
        LocalDateTime bikeEntry = LocalDateTime.of(2026, 3, 23, 10, 0);
        ParkingTicket bikeTicket = lot.park(bike, bikeEntry, SlotType.SMALL, "GATE_A");
        System.out.println("\n>> Parked two-wheeler  | ticket=" + bikeTicket.getTicketId()
                + "  slot=" + bikeTicket.getSlot().getSlotId()
                + "  type=" + bikeTicket.getSlotType());

        // Park a car
        Vehicle sedan = new Car("V2", "MH-02-CD-5678");
        LocalDateTime carEntry = LocalDateTime.of(2026, 3, 23, 10, 15);
        ParkingTicket carTicket = lot.park(sedan, carEntry, SlotType.MEDIUM, "GATE_B");
        System.out.println(">> Parked car          | ticket=" + carTicket.getTicketId()
                + "  slot=" + carTicket.getSlot().getSlotId()
                + "  type=" + carTicket.getSlotType());

        // Park a bus
        Vehicle cityBus = new Bus("V3", "MH-03-EF-9999");
        LocalDateTime busEntry = LocalDateTime.of(2026, 3, 23, 10, 30);
        ParkingTicket busTicket = lot.park(cityBus, busEntry, SlotType.LARGE, "GATE_A");
        System.out.println(">> Parked bus          | ticket=" + busTicket.getTicketId()
                + "  slot=" + busTicket.getSlot().getSlotId()
                + "  type=" + busTicket.getSlotType());

        // ── Status check ─────────────────────────────────────────
        System.out.println("\n=== Availability after parking 3 vehicles ===");
        lot.status().forEach((type, count) ->
                System.out.println("  " + type + ": " + count + " slot(s) free"));

        // Exit two-wheeler
        LocalDateTime bikeExit = LocalDateTime.of(2026, 3, 23, 11, 30);
        Bill bikeBill = lot.exit(bikeTicket, bikeExit);
        System.out.println("\n>> " + bikeBill);

        // Exit car
        LocalDateTime carExit = LocalDateTime.of(2026, 3, 23, 12, 15);
        Bill carBill = lot.exit(carTicket, carExit);
        System.out.println(">> " + carBill);

        // ── Final status ─────────────────────────────────────────
        System.out.println("\n=== Availability after 2 exits ===");
        lot.status().forEach((type, count) ->
                System.out.println("  " + type + ": " + count + " slot(s) free"));
    }
}
