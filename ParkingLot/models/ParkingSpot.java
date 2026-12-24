package ParkingLot.models;

import ParkingLot.enums.SpotStatus;
import ParkingLot.enums.SpotType;
import ParkingLot.enums.VehicleType;
import ParkingLot.models.vehicle.Vehicle;

public class ParkingSpot {
    private final String spotId;
    private final SpotType type;
    private SpotStatus status = SpotStatus.AVAILABLE;
    private Vehicle vehicle;

    public ParkingSpot(String spotId, SpotType type) {
        this.spotId = spotId;
        this.type = type;
    }

    public synchronized boolean canFit(Vehicle vehicle) {
        if (status != SpotStatus.AVAILABLE) return false;

        return switch (vehicle.getVehicleType()) {
            case BIKE -> true;
            case CAR -> type == SpotType.COMPACT || type == SpotType.LARGE;
            case TRUCK -> type == SpotType.LARGE;
        };
    }

    public synchronized boolean occupy(Vehicle vehicle) {
        if (!canFit(vehicle)) return false;
        this.vehicle = vehicle;
        this.status = SpotStatus.OCCUPIED;
        return true;
    }

    public synchronized void release() {
        if (status != SpotStatus.OCCUPIED) {
            throw new IllegalStateException("Spot is not occupied");
        }
        vehicle = null;
        status = SpotStatus.AVAILABLE;
    }

    public String getSpotId() { return spotId; }
    public SpotType getType() { return type; }
    public synchronized SpotStatus getStatus() { return status; }
    public synchronized Vehicle getVehicle() { return vehicle; }
}
