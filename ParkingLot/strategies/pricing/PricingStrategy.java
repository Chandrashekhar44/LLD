package ParkingLot.strategies.pricing;

import ParkingLot.models.ParkingTicket;

public interface PricingStrategy {
    double calculateFee(ParkingTicket ticket);
}
