# Class Model

## Core Entities

### Rider

| Field    | Type   |
| -------- | ------ |
| id       | String |
| name     | String |
| location | double |

---

### Driver

| Field           | Type    |
| --------------- | ------- |
| id              | String  |
| name            | String  |
| currentLocation | double  |
| available       | boolean |
| completedRides  | int     |

---

### Ride

| Field    | Type       |
| -------- | ---------- |
| id       | String     |
| rider    | Rider      |
| driver   | Driver     |
| distance | double     |
| status   | RideStatus |

---

### FareReceipt

| Field       | Type          |
| ----------- | ------------- |
| rideId      | String        |
| amount      | double        |
| generatedAt | LocalDateTime |

---

## Service Layer

### RiderService

Responsibilities:

* Register Rider
* Get Rider

### DriverService

Responsibilities:

* Register Driver
* Update Availability
* View Available Drivers

### RideService

Responsibilities:

* Request Ride
* Assign Driver
* Complete Ride
* Calculate Fare

---

## Repository Layer

* RiderRepository
* DriverRepository
* RideRepository

Repositories store application data in memory using HashMap.
