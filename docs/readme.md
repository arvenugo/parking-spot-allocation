# Smart Parking Lot System

## Project Description

This project is a Low-Level Design (LLD) implementation of a Smart Parking Lot System in Java. The system manages vehicle entry and exit, allocates parking spaces, generates parking tickets, and calculates parking fees based on the parking duration.

The project follows Object-Oriented Design principles and keeps responsibilities separated across models, services, utilities, and strategies, making it easy to extend with additional vehicle types, parking strategies, or pricing policies.

---

## Features

- Vehicle Entry
- Vehicle Exit
- Automatic Parking Spot Allocation
- Parking Ticket Generation
- Parking Fee Calculation
- Multiple Floors Support
- Different Vehicle Types
- Parking Spot Availability Tracking
- Strategy Pattern for Spot Allocation
- Strategy Pattern for Fee Calculation

---

## Package Structure

```
com.smartparking
│
├── model
│   ├── ParkingLot
│   ├── ParkingFloor
│   ├── ParkingSpot
│   ├── Vehicle
│   ├── Ticket
│   └── enums
│
├── service
│   ├── ParkingService
│   ├── SpotAllocationStrategy
│   └── FeeCalculationStrategy
│
├── util
│   └── VehicleValidator
│
├── exception
│
└── Main
```

---

# Class Diagram

```text
                         +----------------+
                         | ParkingService |
                         +----------------+
                         | parkingLot     |
                         | allocationStr  |
                         | feeStrategy    |
                         +----------------+
                         | parkVehicle()  |
                         | exitVehicle()  |
                         +--------+-------+
                                  |
                                  |
                                  v
                         +----------------+
                         |  ParkingLot    |
                         +----------------+
                         | floors         |
                         | activeTickets  |
                         +----------------+
                                  |
                      contains
                                  |
                    +-------------+
                    |
                    v
             +--------------+
             | ParkingFloor |
             +--------------+
             | floorNumber  |
             | spots        |
             +------+-------+
                    |
             contains
                    |
          +---------+
          |
          v
    +---------------+
    | ParkingSpot   |
    +---------------+
    | spotId        |
    | spotType      |
    | occupied      |
    | vehicle       |
    +---------------+

Vehicle -------------------------> ParkingSpot

+-----------+
| Vehicle   |
+-----------+
| number    |
| type      |
+-----------+

Ticket

+----------------+
| Ticket         |
+----------------+
| ticketId       |
| vehicle        |
| parkingSpot    |
| entryTime      |
| exitTime       |
+----------------+

SpotAllocationStrategy
        ▲
        |
+----------------------+
| NearestSpotStrategy  |
+----------------------+

FeeCalculationStrategy
        ▲
        |
+----------------------+
| HourlyFeeStrategy    |
+----------------------+
```

---

# Design Decisions

## 1. Separation of Responsibilities

The project separates different responsibilities into dedicated classes.

- Models represent the data.
- Services contain the business logic.
- Strategies encapsulate interchangeable algorithms.
- Utilities perform validation.
- Exceptions handle error scenarios.

This improves maintainability and readability.

---

## 2. Strategy Pattern

The Strategy Pattern is used for:

- Parking Spot Allocation
- Fee Calculation

This allows different implementations without modifying the core service.

Examples:

- Nearest Spot Allocation
- Random Spot Allocation
- Reserved Spot Allocation

Fee calculation can later support:

- Hourly pricing
- Daily pricing
- Weekend pricing
- Membership discounts

---

## 3. Parking Service as the Controller

`ParkingService` acts as the central class coordinating the entire parking process.

Responsibilities include:

- Validating vehicles
- Allocating parking spots
- Creating tickets
- Processing vehicle exits
- Calculating parking fees
- Updating parking availability

---

## 4. ParkingLot Contains Floors

A parking lot is composed of multiple floors.

Each floor contains multiple parking spots.

This hierarchical design mirrors a real-world parking lot.

---

## 5. ParkingSpot Knows Its Vehicle

Each parking spot stores:

- Spot ID
- Spot Type
- Occupancy Status
- Parked Vehicle

This allows quick lookup and simplifies vacancy management.

---

## 6. Ticket Stores Parking Information

A ticket contains:

- Ticket ID
- Vehicle
- Allocated Spot
- Entry Time
- Exit Time

The ticket acts as the source of truth for fee calculation.

---

## 7. Vehicle Validation Utility

Vehicle number validation is isolated in a utility class.

Benefits include:

- Cleaner service logic
- Reusable validation
- Easier testing

---

## 8. Exception Handling

Custom exceptions are used for scenarios such as:

- Invalid Vehicle Number
- Parking Lot Full
- Invalid Ticket
- Spot Not Found

This provides meaningful error messages instead of generic exceptions.

---

## 9. Extensibility

The design supports future enhancements without major code changes.

Possible extensions include:

- Electric vehicle charging spots
- Reserved parking
- Multi-level pricing
- Online reservations
- Payment gateway integration
- QR code ticketing
- Admin dashboard
- Parking analytics
- Membership discounts

---



# Object-Oriented Principles Used

- Encapsulation
- Abstraction
- Inheritance (Strategy Implementations)
- Polymorphism (Strategy Pattern)
- Composition (`ParkingLot → ParkingFloor → ParkingSpot`)
- Single Responsibility Principle
- Open/Closed Principle
- Dependency Inversion Principle

---

# Future Improvements

- Database Integration
- Spring Boot REST APIs
- JWT Authentication
- Payment Gateway
- Reservation System
- Admin Portal
- Parking History
- Reports & Analytics
- Notification Service
- Dynamic Pricing