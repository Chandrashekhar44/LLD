package ParkingLot.strategies.payment;

public class UpiPayment implements PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("Processing UPI payment: Rs. " + amount);
        return true;
    }
}
