package ParkingLot.models.vehicle;

import ParkingLot.enums.VehicleType;

public class Car extends Vehicle {
    public Car(String registrationNumber) {
        super(registrationNumber, VehicleType.CAR);
    }
}
