package ParkingLot.strategies.payment;

public class CashPayment implements PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("Accepting cash payment: Rs. " + amount);
        return true;
    }
}
