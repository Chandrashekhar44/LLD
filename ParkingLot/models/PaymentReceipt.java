package ParkingLot.models;

import java.time.LocalDateTime;

import ParkingLot.enums.PaymentStatus;
import ParkingLot.enums.PaymentType;

public class PaymentReceipt {
    private final String receiptId;
    private final String ticketId;
    private final double amount;
    private final PaymentType paymentType;
    private final PaymentStatus status;
    private final LocalDateTime paymentTime;

    public PaymentReceipt(String receiptId, String ticketId, double amount,
                          PaymentType paymentType, PaymentStatus status) {
        this.receiptId = receiptId;
        this.ticketId = ticketId;
        this.amount = amount;
        this.paymentType = paymentType;
        this.status = status;
        this.paymentTime = LocalDateTime.now();
    }

    public String getReceiptId() { return receiptId; }
    public String getTicketId() { return ticketId; }
    public double getAmount() { return amount; }
    public PaymentType getPaymentType() { return paymentType; }
    public PaymentStatus getStatus() { return status; }
    public LocalDateTime getPaymentTime() { return paymentTime; }
}
