package ParkingLot.models;

import java.util.List;

import ParkingLot.enums.PaymentType;
import ParkingLot.gates.EntryGate;
import ParkingLot.gates.ExitGate;
import ParkingLot.models.vehicle.Vehicle;
import ParkingLot.services.ParkingManager;

public class ParkingLot {
    private final String id;
    private final String name;
    private final List<ParkingFloor> floors;
    private final List<EntryGate> entryGates;
    private final List<ExitGate> exitGates;
    private final ParkingManager parkingManager;

    public ParkingLot(String id, String name, List<ParkingFloor> floors,
                      List<EntryGate> entryGates, List<ExitGate> exitGates,
                      ParkingManager parkingManager) {
        this.id = id;
        this.name = name;
        this.floors = List.copyOf(floors);
        this.entryGates = List.copyOf(entryGates);
        this.exitGates = List.copyOf(exitGates);
        this.parkingManager = parkingManager;
    }

    public ParkingTicket parkVehicle(Vehicle vehicle, int gateIndex) {
        return entryGates.get(gateIndex).issueTicket(vehicle, this);
    }

    public PaymentReceipt exitVehicle(String ticketId, PaymentType type, int gateIndex) {
        return exitGates.get(gateIndex).processExit(ticketId, type);
    }

    public List<ParkingFloor> getFloors() { return floors; }
    public ParkingManager getParkingManager() { return parkingManager; }
    public String getId() { return id; }
    public String getName() { return name; }
}
