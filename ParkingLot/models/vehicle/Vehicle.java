package ParkingLot.models.vehicle;

import ParkingLot.enums.VehicleType;

public abstract class Vehicle {
    private final String registrationNumber;
    private final VehicleType vehicleType;

    protected Vehicle(String registrationNumber, VehicleType vehicleType) {
        if (registrationNumber == null || registrationNumber.isBlank()) {
            throw new IllegalArgumentException("Registration number is required");
        }
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}
