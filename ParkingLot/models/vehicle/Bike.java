package ParkingLot.models.vehicle;

import ParkingLot.enums.VehicleType;

public class Bike extends Vehicle {
    public Bike(String registrationNumber) {
        super(registrationNumber, VehicleType.BIKE);
    }
}
