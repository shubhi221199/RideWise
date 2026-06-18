# RideWise - Console Based Ride Booking System

## Overview

RideWise is a console-based ride booking application developed using Java and Object-Oriented Design principles.

The project demonstrates:

* Object-Oriented Programming (OOP)
* SOLID Principles
* Strategy Design Pattern
* Layered Architecture
* Low Coupling and High Cohesion
* Extensible Ride Matching and Fare Calculation Logic

The system allows riders to request rides, drivers to accept rides through a matching strategy, and fares to be calculated through pluggable pricing strategies.

---

## Features

### Rider Management

* Register Rider
* View Riders
* Get Rider by ID

### Driver Management

* Register Driver
* View Available Drivers
* Update Driver Availability

### Ride Management

* Request Ride
* Assign Driver
* Complete Ride
* View Ride History

### Fare Management

* Calculate fare using configurable pricing strategies

---

## Project Structure

```text
com.airtribe.ridewise

├── model
│   ├── Rider
│   ├── Driver
│   ├── Ride
│   └── FareReceipt
│
├── enums
│   ├── RideStatus
│   └── VehicleType
│
├── repository
│   ├── RiderRepository
│   ├── DriverRepository
│   └── RideRepository
│
├── service
│   ├── RiderService
│   ├── DriverService
│   └── RideService
│
├── strategy
│   ├── fare
│   │   ├── FareStrategy
│   │   ├── DefaultFareStrategy
│   │   └── PeakHourFareStrategy
│   │
│   └── matching
│       ├── RideMatchingStrategy
│       ├── NearestDriverStrategy
│       └── LeastActiveDriverStrategy
│
├── exception
│   ├── RideNotFoundException
│   ├── RiderNotFoundException
│   ├── DriverNotFoundException
│   └── NoDriverAvailableException
│
├── util
│   ├── IdGenerator
│   └── LocationUtil
│
└── Main
```

---

## Domain Models

### Rider

Represents a customer requesting rides.

Attributes:

* id
* name
* location

### Driver

Represents a driver available for ride allocation.

Attributes:

* id
* name
* currentLocation
* available
* completedRides

### Ride

Represents a ride request.

Attributes:

* id
* rider
* driver
* distance
* status

### FareReceipt

Represents fare details generated after ride completion.

Attributes:

* rideId
* amount
* generatedAt

---

## Design Patterns Used

### Strategy Pattern

Used to make ride allocation and fare calculation extensible.

#### Ride Matching Strategies

```java
public interface RideMatchingStrategy
```

Implementations:

* NearestDriverStrategy
* LeastActiveDriverStrategy

#### Fare Calculation Strategies

```java
public interface FareStrategy
```

Implementations:

* DefaultFareStrategy
* PeakHourFareStrategy

This enables new strategies to be added without modifying existing business logic.

---

## SOLID Principles

### Single Responsibility Principle (SRP)

Each class has one responsibility.

Examples:

* RiderService manages riders
* DriverService manages drivers
* RideService manages rides

### Open Closed Principle (OCP)

New fare calculation and ride matching strategies can be added without modifying RideService.

### Liskov Substitution Principle (LSP)

Any implementation of FareStrategy or RideMatchingStrategy can replace another without affecting functionality.

### Interface Segregation Principle (ISP)

Small focused interfaces:

* FareStrategy
* RideMatchingStrategy

### Dependency Inversion Principle (DIP)

RideService depends on abstractions:

```java
private final RideMatchingStrategy rideMatchingStrategy;
private final FareStrategy fareStrategy;
```

instead of concrete implementations.

---

## Design Principles

### DRY

Common ride allocation logic is centralized in RideService.

### KISS

Simple and readable domain model.

### YAGNI

Only MVP features are implemented.

### Law of Demeter

Services interact only with their direct collaborators.

---

## Ride Lifecycle

```text
REQUESTED
     ↓
ASSIGNED
     ↓
COMPLETED

or

REQUESTED
     ↓
CANCELLED
```

---

## Menu Options

```text
1. Add Rider
2. Add Driver
3. View Available Drivers
4. View Riders
5. Request Ride
6. Complete Ride
7. View Rides
8. Exit
```

---

## How To Run

### Compile

```bash
javac -d out src/com/airtribe/ridewise/**/*.java
```

### Run

```bash
java -cp out com.airtribe.ridewise.Main
```

---

## Sample Flow

```text
Add Rider
Add Driver
Request Ride
Ride Assigned
Complete Ride
View Ride History
```

---

## Future Enhancements

* Multiple vehicle categories
* Dynamic surge pricing
* Ride cancellation
* Driver ratings
* Rider ratings
* Persistent database support
* REST API layer using Spring Boot

---

## Author

Shubhi Sharma

Java | React | Full Stack Developer
