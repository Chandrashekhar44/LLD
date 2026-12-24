package ParkingLot.models;

import java.util.List;

import ParkingLot.enums.SpotStatus;

public class ParkingFloor {
    private final int floorNumber;
    private final List<ParkingSpot> spots;

    public ParkingFloor(int floorNumber, List<ParkingSpot> spots) {
        this.floorNumber = floorNumber;
        this.spots = List.copyOf(spots);
    }

    public List<ParkingSpot> getAvailableSpots() {
        return spots.stream()
                .filter(spot -> spot.getStatus() == SpotStatus.AVAILABLE)
                .toList();
    }

    public int getFloorNumber() { return floorNumber; }
    public List<ParkingSpot> getSpots() { return spots; }
}
