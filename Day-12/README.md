# Day 12 – Set 2: Vehicle Rental System

## Overview
A beginner-friendly Core Java console application for a vehicle rental company.
It demonstrates enum, abstract classes, inheritance, encapsulation, method
overriding, runtime polymorphism, interfaces, composition and the Single
Responsibility Principle.

## Requirements
- JDK 8 or later
- Any Java IDE or terminal

## Compile and run
Open a terminal in this folder and run:

```bash
javac *.java
java Main
```

## Daily rental rates
| Vehicle | Daily rate |
|---|---:|
| Car | Rs. 2,000 |
| Bike | Rs. 800 |
| Van | Rs. 3,000 |

## Late-fee rules
| Vehicle | Late fee |
|---|---:|
| Car | Rs. 500 per late day |
| Bike | Rs. 150 per late day |
| Van | Rs. 800 per late day |

The sample program uses two late days when demonstrating each vehicle's
late-fee method. The sample rental bill uses a car for 3 days and 1 late day.

## Task-wise explanation

### Task 1 – VehicleType enum
`VehicleType` contains CAR, BIKE and VAN. Each enum constant stores its
daily rental rate.

### Task 2 – Abstract Vehicle and validation
`Vehicle` is abstract and declares `lateFee(int lateDays)`. Its child classes
must implement this method. The registration number is private and final.
The constructor validates the number using a simple Indian registration
format such as `TN01AB1234`. Getters provide read-only access.

### Task 3 – Car, Bike and Van
The three classes extend `Vehicle` and override `lateFee()`. A `Vehicle[]`
stores all three types. Calling `lateFee()` in a loop invokes the correct
subclass implementation at runtime. This is runtime polymorphism.

### Task 4 – Composition and Insurable
`Rental` has a `Vehicle` and a `Customer`; this is composition (HAS-A).
`Insurable` is an interface implemented by Car and Bike.

**Abstract class vs interface**
- An abstract class can store common instance data and constructors, and
  can contain both abstract and concrete methods. A class can extend only
  one class.
- An interface defines a contract that implementing classes agree to
  provide. A class can implement multiple interfaces.
- Here, `Vehicle` is the shared base with common state, while `Insurable`
  is an additional capability that selected vehicle types provide.

### Task 5 – Refactoring the God class
A God class performs too many unrelated responsibilities. This solution
separates them:
- `Rental` stores the rental relationship and calculates rental amounts.
- `Billing` formats and prints the bill.
- `RentalPrinter` displays vehicle details.
- `Main` creates objects and coordinates the demonstration.

This applies the **Single Responsibility Principle (SRP)**: each class
should have one main responsibility and one reason to change.

## Composition versus inheritance
- Inheritance represents an IS-A relationship. For example, `Car IS-A Vehicle`.
- Composition represents a HAS-A relationship. For example, `Rental HAS-A
  Vehicle` and `Rental HAS-A Customer`.
- A customer is not a type of vehicle, and a rental is not a type of vehicle.
  Therefore, these relationships should use composition, not inheritance.

## Class diagram

```mermaid
classDiagram
    class Vehicle {
        <<abstract>>
        -String registrationNumber
        -VehicleType type
        +getRegistrationNumber() String
        +getType() VehicleType
        +getDailyRate() double
        +lateFee(int) double*
    }
    class Car {
        +lateFee(int) double
        +calculateInsurance() double
    }
    class Bike {
        +lateFee(int) double
        +calculateInsurance() double
    }
    class Van {
        +lateFee(int) double
    }
    class Insurable {
        <<interface>>
        +calculateInsurance() double
    }
    class Customer {
        -int customerId
        -String name
    }
    class Rental {
        -Vehicle vehicle
        -Customer customer
        +calculateAmount(int) double
        +calculateAmount(int,int) double
    }
    class Billing {
        +printBill(Rental,int,int) void
    }
    class RentalPrinter {
        +printVehicleDetails(Vehicle[]) void
    }
    Vehicle <|-- Car
    Vehicle <|-- Bike
    Vehicle <|-- Van
    Insurable <|.. Car
    Insurable <|.. Bike
    Rental o-- Vehicle
    Rental o-- Customer
    Billing ..> Rental
    RentalPrinter ..> Vehicle
```

## Sample output

```text
------ LATE FEE DETAILS ------
CAR (TN01AB1234): Rs. 1000.00
BIKE (TN02CD5678): Rs. 300.00
VAN (KA03EF9012): Rs. 1600.00

------ INSURANCE DETAILS ------
Insurance amount: Rs. 1500.00
Insurance amount: Rs. 500.00
---------- RENTAL BILL ----------
Customer ID       : 101
Customer Name     : Arun
Vehicle Type      : CAR
Registration No.  : TN01AB1234
Rental Days       : 3
Daily Rate        : Rs. 2000.00
Rental Charge     : Rs. 6000.00
Late Days         : 1
Late Fee          : Rs. 500.00
Total Amount      : Rs. 6500.00
---------------------------------
------ AVAILABLE VEHICLES ------
CAR | Registration: TN01AB1234 | Daily rate: Rs. 2000.0
BIKE | Registration: TN02CD5678 | Daily rate: Rs. 800.0
VAN | Registration: KA03EF9012 | Daily rate: Rs. 3000.0
--------------------------------
```

## Note
The rates and fee rules are sample business rules for this assignment.
The registration-number validation is intentionally simplified for
learning purposes; it is not a complete official vehicle-registration validator.
