package ParkingLot.strategies.allocation;

import ParkingLot.models.ParkingLot;
import ParkingLot.models.ParkingSpot;
import ParkingLot.models.vehicle.Vehicle;

public interface SpotAllocationStrategy {
    ParkingSpot findSpot(Vehicle vehicle, ParkingLot parkingLot, int entryFloor);
}
