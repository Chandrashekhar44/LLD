# ParkingLot – Low-Level Design

A Java-based Low-Level Design implementation of a multi-floor Parking Lot System, focusing on Object-Oriented Design, SOLID principles, class responsibilities, and relationships between components.

## Concepts Covered

- **OOP Principles:** Abstraction, Encapsulation, Inheritance, and Polymorphism.
- **SOLID Principles:** Clean and maintainable object-oriented design.
- **Strategy Pattern:** Parking spot allocation, pricing, and payment methods.
- **Factory Pattern:** Creating payment strategies.
- **UML:** Class relationships, associations, composition, inheritance, and dependencies.
- **Separation of Concerns:** Clear responsibilities across different components.

## UML Class Diagram

![ParkingLot UML](ParkingLot.png)

## Project Structure

```text
ParkingLot/
│
├── Main.java
│
├── enums/
│   ├── VehicleType.java
│   ├── SpotType.java
│   ├── SpotStatus.java
│   ├── TicketStatus.java
│   ├── PaymentType.java
│   └── PaymentStatus.java
│
├── models/
│   ├── ParkingLot.java
│   ├── ParkingFloor.java
│   ├── ParkingSpot.java
│   ├── ParkingTicket.java
│   ├── PaymentReceipt.java
│   │
│   └── vehicle/
│       ├── Vehicle.java
│       ├── Car.java
│       ├── Bike.java
│       └── Truck.java
│
├── gates/
│   ├── EntryGate.java
│   └── ExitGate.java
│
├── services/
│   ├── ParkingManager.java
│   └── PaymentService.java
│
├── strategies/
│   ├── allocation/
│   │   ├── SpotAllocationStrategy.java
│   │   └── NearestSpotStrategy.java
│   │
│   ├── pricing/
│   │   ├── PricingStrategy.java
│   │   └── HourlyPricingStrategy.java
│   │
│   └── payment/
│       ├── PaymentStrategy.java
│       ├── UpiPayment.java
│       ├── CardPayment.java
│       └── CashPayment.java
│
└── factories/
    └── PaymentFactory.java
```

## Design Patterns

| Pattern | Usage |
|---|---|
| Strategy | Spot allocation |
| Strategy | Pricing calculation |
| Strategy | Payment processing |
| Factory | Payment strategy creation |

## Tech Stack

- Java 17
- Object-Oriented Programming
- SOLID Principles
- UML Class Diagrams
- Design Patterns

## Execution

Compile:

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java).FullName
```

Run:

```powershell
java -cp out parkinglot.Main
```

---

**Focus:** Practising Low-Level Design through class modeling, object relationships, separation of responsibilities, and extensible object-oriented architecture.