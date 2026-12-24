package ParkingLot;
import java.util.List;

import ParkingLot.enums.PaymentType;
import ParkingLot.enums.SpotType;
import ParkingLot.factories.PaymentFactory;
import ParkingLot.gates.EntryGate;
import ParkingLot.gates.ExitGate;
import ParkingLot.models.ParkingFloor;
import ParkingLot.models.ParkingLot;
import ParkingLot.models.ParkingSpot;
import ParkingLot.models.ParkingTicket;
import ParkingLot.models.vehicle.*;
import ParkingLot.models.PaymentReceipt;
import ParkingLot.models.vehicle.Vehicle;
import ParkingLot.services.ParkingManager;
import ParkingLot.services.PaymentService;
import ParkingLot.strategies.allocation.NearestSpotStrategy;
import ParkingLot.strategies.allocation.SpotAllocationStrategy;
import ParkingLot.strategies.pricing.HourlyPricingStrategy;
import ParkingLot.strategies.pricing.PricingStrategy;
public class Main {

    public static void main(String[] args) throws InterruptedException {

        printHeader("PARKING LOT MANAGEMENT SYSTEM");

        // 1. Create parking floors and spots
        ParkingFloor floor1 = new ParkingFloor(1, List.of(
                new ParkingSpot("B1", SpotType.BIKE),
                new ParkingSpot("C1", SpotType.COMPACT),
                new ParkingSpot("L1", SpotType.LARGE)
        ));

        ParkingFloor floor2 = new ParkingFloor(2, List.of(
                new ParkingSpot("B2", SpotType.BIKE),
                new ParkingSpot("C2", SpotType.COMPACT),
                new ParkingSpot("L2", SpotType.LARGE)
        ));

        // 2. Configure allocation and pricing strategies
        SpotAllocationStrategy allocationStrategy =
                new NearestSpotStrategy();

        PricingStrategy pricingStrategy =
                new HourlyPricingStrategy(30.0);

        // 3. Initialize payment components
        PaymentFactory paymentFactory = new PaymentFactory();

        PaymentService paymentService =
                new PaymentService(pricingStrategy, paymentFactory);

        // 4. Initialize parking manager
        ParkingManager parkingManager =
                new ParkingManager(allocationStrategy);

        // 5. Create gates
        EntryGate entryGate1 = new EntryGate("ENTRY-1", 1);
        EntryGate entryGate2 = new EntryGate("ENTRY-2", 2);

        ExitGate exitGate1 =
                new ExitGate("EXIT-1", paymentService, parkingManager);

        ExitGate exitGate2 =
                new ExitGate("EXIT-2", paymentService, parkingManager);

        // 6. Initialize parking lot
        ParkingLot parkingLot = new ParkingLot(
                "LOT-01",
                "Main Parking Lot",
                List.of(floor1, floor2),
                List.of(entryGate1, entryGate2),
                List.of(exitGate1, exitGate2),
                parkingManager
        );

        System.out.println("\nParking lot initialized successfully.");
        displayAvailability(parkingLot);

        Vehicle car = new Car("TS09AB1234");
        Vehicle bike = new Bike("TS09CD5678");
        Vehicle truck = new Truck("TS09EF9012");

        // 8. Vehicle entry
        printHeader("VEHICLE ENTRY");

        ParkingTicket carTicket =
                entryGate1.issueTicket(car, parkingLot);

        ParkingTicket bikeTicket =
                entryGate1.issueTicket(bike, parkingLot);

        ParkingTicket truckTicket =
                entryGate2.issueTicket(truck, parkingLot);

        displayTicket(carTicket);
        displayTicket(bikeTicket);
        displayTicket(truckTicket);

        // 9. Current parking status
        printHeader("PARKING STATUS AFTER ENTRY");
        displayAvailability(parkingLot);

        // 10. Simulate parking duration
        System.out.println("\nVehicles are currently parked...");
        Thread.sleep(1500);

        // 11. Process vehicle exits
        printHeader("VEHICLE EXIT AND PAYMENT");

        processVehicleExit(
                "CAR",
                carTicket,
                exitGate1,
                PaymentType.UPI
        );

        processVehicleExit(
                "BIKE",
                bikeTicket,
                exitGate1,
                PaymentType.CARD
        );

        processVehicleExit(
                "TRUCK",
                truckTicket,
                exitGate2,
                PaymentType.CASH
        );

        // 12. Final parking status
        printHeader("FINAL PARKING STATUS");
        displayAvailability(parkingLot);

        // 13. Final ticket status
        printHeader("FINAL TICKET STATUS");

        displayTicket(carTicket);
        displayTicket(bikeTicket);
        displayTicket(truckTicket);

        printHeader("PARKING LOT SESSION COMPLETED");
    }

    private static void processVehicleExit(
            String vehicleName,
            ParkingTicket ticket,
            ExitGate exitGate,
            PaymentType paymentType
    ) {

        System.out.println("\n" + vehicleName + " EXIT");

        PaymentReceipt receipt =
                exitGate.processExit(ticket.getTicketId(), paymentType);

        if (receipt == null) {
            System.out.println("Exit failed.");
            return;
        }

        System.out.println("Receipt ID : " + receipt.getReceiptId());
        System.out.println("Amount     : Rs. " + receipt.getAmount());
        System.out.println("Method     : " + receipt.getPaymentType());
        System.out.println("Payment    : " + receipt.getStatus());
        System.out.println("Ticket     : " + ticket.getStatus());
    }

    private static void displayTicket(ParkingTicket ticket) {

        if (ticket == null) {
            System.out.println("Ticket generation failed.");
            return;
        }

        System.out.println("\nTicket ID : " + ticket.getTicketId());
        System.out.println("Vehicle   : " +
                ticket.getVehicle().getRegistrationNumber());
        System.out.println("Spot      : " +
                ticket.getParkingSpot().getSpotId());
        System.out.println("Status    : " + ticket.getStatus());
    }

    private static void displayAvailability(ParkingLot parkingLot) {

        for (ParkingFloor floor : parkingLot.getFloors()) {

            System.out.println("\nFloor " + floor.getFloorNumber());

            for (ParkingSpot spot : floor.getSpots()) {

                System.out.println(
                        spot.getSpotId() + " | " +
                        spot.getType() + " | " +
                        spot.getStatus()
                );
            }
        }
    }

    private static void printHeader(String title) {

        System.out.println("\n========================================");
        System.out.println("       " + title);
        System.out.println("========================================");
    }
}