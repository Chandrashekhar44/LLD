package ParkingLot.strategies.payment;

public class CardPayment implements PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("Processing card payment: Rs. " + amount);
        return true;
    }
}
