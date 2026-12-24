package ParkingLot.services;

import java.util.UUID;

import ParkingLot.enums.PaymentStatus;
import ParkingLot.enums.PaymentType;
import ParkingLot.factories.PaymentFactory;
import ParkingLot.models.ParkingTicket;
import ParkingLot.models.PaymentReceipt;
import ParkingLot.strategies.payment.PaymentStrategy;
import ParkingLot.strategies.pricing.PricingStrategy;

public class PaymentService {
    private final PricingStrategy pricingStrategy;
    private final PaymentFactory paymentFactory;

    public PaymentService(PricingStrategy pricingStrategy, PaymentFactory paymentFactory) {
        this.pricingStrategy = pricingStrategy;
        this.paymentFactory = paymentFactory;
    }

    public PaymentReceipt processPayment(ParkingTicket ticket, PaymentType paymentType) {
        double amount = pricingStrategy.calculateFee(ticket);
        PaymentStrategy strategy = paymentFactory.getPaymentMethod(paymentType);
        boolean success = strategy.pay(amount);

        return new PaymentReceipt(
                UUID.randomUUID().toString(),
                ticket.getTicketId(),
                amount,
                paymentType,
                success ? PaymentStatus.SUCCESS : PaymentStatus.FAILED
        );
    }
}
