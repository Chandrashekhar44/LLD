package ParkingLot.services;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import ParkingLot.enums.TicketStatus;
import ParkingLot.gates.EntryGate;
import ParkingLot.models.*;
import ParkingLot.models.vehicle.Vehicle;
import ParkingLot.strategies.allocation.SpotAllocationStrategy;

public class ParkingManager {
    private final SpotAllocationStrategy allocationStrategy;
    private final Map<String, ParkingTicket> activeTickets = new ConcurrentHashMap<>();

    public ParkingManager(SpotAllocationStrategy allocationStrategy) {
        this.allocationStrategy = allocationStrategy;
    }

    public ParkingTicket parkVehicle(Vehicle vehicle, ParkingLot lot, EntryGate gate) {
        ParkingSpot spot = allocationStrategy.findSpot(vehicle, lot, gate.getFloorNumber());
        if (spot == null) throw new IllegalStateException("No compatible spot available");
        if (!spot.occupy(vehicle)) throw new IllegalStateException("Allocation conflict; retry");

        ParkingTicket ticket = new ParkingTicket(UUID.randomUUID().toString(), vehicle, spot);
        activeTickets.put(ticket.getTicketId(), ticket);
        return ticket;
    }

    public ParkingTicket getActiveTicket(String ticketId) {
        ParkingTicket ticket = activeTickets.get(ticketId);
        if (ticket == null) throw new IllegalArgumentException("Active ticket not found");
        return ticket;
    }

    public synchronized void releaseSpot(ParkingTicket ticket) {
        ParkingTicket active = getActiveTicket(ticket.getTicketId());
        if (active.getStatus() != TicketStatus.PAID) {
            throw new IllegalStateException("Ticket must be paid before spot release");
        }
        active.getParkingSpot().release();
        active.close();
        activeTickets.remove(active.getTicketId());
    }
}
