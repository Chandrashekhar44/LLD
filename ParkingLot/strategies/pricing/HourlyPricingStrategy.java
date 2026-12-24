package ParkingLot.strategies.pricing;

import ParkingLot.models.ParkingTicket;

public class HourlyPricingStrategy implements PricingStrategy {
    private final double hourlyRate;

    public HourlyPricingStrategy(double hourlyRate) {
        if (hourlyRate < 0) throw new IllegalArgumentException("Rate cannot be negative");
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateFee(ParkingTicket ticket) {
        long minutes = ticket.getDurationInMinutes();
        long billableHours = (minutes + 59) / 60;
        return billableHours * hourlyRate;
    }
}
