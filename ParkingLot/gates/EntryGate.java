package ParkingLot.gates;

import ParkingLot.models.ParkingLot;
import ParkingLot.models.ParkingTicket;
import ParkingLot.models.vehicle.Vehicle;

public class EntryGate {
    private final String gateId;
    private final int floorNumber;

    public EntryGate(String gateId, int floorNumber) {
        this.gateId = gateId;
        this.floorNumber = floorNumber;
    }

    public ParkingTicket issueTicket(Vehicle vehicle, ParkingLot lot) {
        return lot.getParkingManager().parkVehicle(vehicle, lot, this);
    }

    public String getGateId() { return gateId; }
    public int getFloorNumber() { return floorNumber; }
}
