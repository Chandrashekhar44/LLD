package ParkingLot.strategies.allocation;

import java.util.Comparator;

import ParkingLot.models.ParkingFloor;
import ParkingLot.models.ParkingLot;
import ParkingLot.models.ParkingSpot;
import ParkingLot.models.vehicle.Vehicle;

public class NearestSpotStrategy implements SpotAllocationStrategy {
    @Override
    public ParkingSpot findSpot(Vehicle vehicle, ParkingLot parkingLot, int entryFloor) {
        return parkingLot.getFloors().stream()
                .sorted(Comparator
                        .comparingInt((ParkingFloor floor) ->
                                Math.abs(floor.getFloorNumber() - entryFloor))
                        .thenComparingInt(ParkingFloor::getFloorNumber))
                .flatMap(floor -> floor.getAvailableSpots().stream())
                .filter(spot -> spot.canFit(vehicle))
                .findFirst()
                .orElse(null);
    }
}
