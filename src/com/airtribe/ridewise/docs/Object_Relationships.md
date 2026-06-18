# Object Relationships

## Entity Relationships

```text
Rider
  |
  | requests
  v
Ride
  ^
  |
assigned to
  |
Driver
```

A Rider can create multiple rides.

A Driver can complete multiple rides over time.

Each Ride contains:

* One Rider
* One Driver
* One RideStatus

---

## Service Relationships

```text
RideService
   |
   |----> RideRepository
   |
   |----> DriverRepository
   |
   |----> RideMatchingStrategy
   |
   |----> FareStrategy
```

RideService coordinates ride allocation and fare generation.

---

## Strategy Relationships

```text
RideMatchingStrategy
        |
        +---- NearestDriverStrategy
        |
        +---- LeastActiveDriverStrategy
```

```text
FareStrategy
        |
        +---- DefaultFareStrategy
        |
        +---- PeakHourFareStrategy
```

Strategies allow behavior changes without modifying RideService.

---

## Repository Relationships

```text
RiderService  ----> RiderRepository

DriverService ----> DriverRepository

RideService   ----> RideRepository
```

Repositories act as an in-memory persistence layer.
