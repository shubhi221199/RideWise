# Requirements

## Functional Requirements

### Rider Management

* Register riders
* Retrieve rider information

### Driver Management

* Register drivers
* View available drivers
* Update driver availability

### Ride Management

* Request a ride
* Match rider with driver
* Complete ride
* View ride history

### Fare Management

* Calculate fare using configurable pricing strategies

---

## Ride Statuses

* REQUESTED
* ASSIGNED
* COMPLETED
* CANCELLED

---

## Non-Functional Requirements

* Extensible pricing algorithms
* Extensible driver matching strategies
* Low coupling
* High cohesion
* Maintainable architecture
* SOLID compliance

---

## Design Constraints

* Console-based application
* In-memory storage
* Layered architecture
* Strategy Pattern for extensibility
