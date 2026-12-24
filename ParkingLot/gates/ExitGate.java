package ParkingLot.gates;

import ParkingLot.enums.PaymentStatus;
import ParkingLot.enums.PaymentType;
import ParkingLot.models.ParkingTicket;
import ParkingLot.models.PaymentReceipt;
import ParkingLot.services.ParkingManager;
import ParkingLot.services.PaymentService;

public class ExitGate {
    private final String gateId;
    private final PaymentService paymentService;
    private final ParkingManager parkingManager;

    public ExitGate(String gateId, PaymentService paymentService, ParkingManager parkingManager) {
        this.gateId = gateId;
        this.paymentService = paymentService;
        this.parkingManager = parkingManager;
    }

    public PaymentReceipt processExit(String ticketId, PaymentType paymentType) {
        ParkingTicket ticket = parkingManager.getActiveTicket(ticketId);
        PaymentReceipt receipt = paymentService.processPayment(ticket, paymentType);

        if (receipt.getStatus() == PaymentStatus.SUCCESS) {
            ticket.markPaid();
            parkingManager.releaseSpot(ticket);
        }
        return receipt;
    }

    public String getGateId() { return gateId; }
}
