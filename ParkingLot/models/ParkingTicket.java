package ParkingLot.models;

import java.time.Duration;
import java.time.LocalDateTime;

import ParkingLot.enums.TicketStatus;
import ParkingLot.models.vehicle.Vehicle;

public class ParkingTicket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private TicketStatus status = TicketStatus.ACTIVE;

    public ParkingTicket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = LocalDateTime.now();
    }

    public long getDurationInMinutes() {
        LocalDateTime end = exitTime == null ? LocalDateTime.now() : exitTime;
        return Math.max(1, Duration.between(entryTime, end).toMinutes());
    }

    public synchronized void markPaid() {
        if (status != TicketStatus.ACTIVE) {
            throw new IllegalStateException("Ticket is not active");
        }
        status = TicketStatus.PAID;
    }

    public synchronized void close() {
        if (status != TicketStatus.PAID) {
            throw new IllegalStateException("Payment not completed");
        }
        exitTime = LocalDateTime.now();
        status = TicketStatus.CLOSED;
    }

    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSpot getParkingSpot() { return parkingSpot; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public synchronized LocalDateTime getExitTime() { return exitTime; }
    public synchronized TicketStatus getStatus() { return status; }
}
