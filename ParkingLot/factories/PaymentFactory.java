package ParkingLot.factories;

import ParkingLot.enums.PaymentType;
import ParkingLot.strategies.payment.*;

public class PaymentFactory {
    public PaymentStrategy getPaymentMethod(PaymentType type) {
        return switch (type) {
            case UPI -> new UpiPayment();
            case CARD -> new CardPayment();
            case CASH -> new CashPayment();
        };
    }
}
