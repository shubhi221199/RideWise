package com.airtribe.ridewise.service;

import com.airtribe.ridewise.enums.RideStatus;
import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.exception.RideNotFoundException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.repository.DriverRepository;
import com.airtribe.ridewise.repository.RideRepository;
import com.airtribe.ridewise.strategy.fare.FareStrategy;
import com.airtribe.ridewise.strategy.matching.RideMatchingStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.List;


public class RideService {

    private final RideRepository rideRepository;
    private final DriverRepository driverRepository;

    private final RideMatchingStrategy rideMatchingStrategy;
    private final FareStrategy fareStrategy;

    public RideService(RideRepository rideRepository, DriverRepository driverRepository, RideMatchingStrategy rideMatchingStrategy, FareStrategy fareStrategy) {

        this.rideRepository = rideRepository;
        this.driverRepository = driverRepository;
        this.rideMatchingStrategy = rideMatchingStrategy;
        this.fareStrategy = fareStrategy;
    }

    public Ride requestRide(Rider rider, double distance) {

        List<Driver> drivers = driverRepository.findAll().stream().toList();

        Driver assignedDriver = rideMatchingStrategy.findDriver(rider, drivers);

        if (assignedDriver == null) {
            throw new NoDriverAvailableException("No drivers available");
        }

        assignedDriver.setAvailable(false);

        Ride ride = new Ride(IdGenerator.generateId(), rider, distance);

        ride.setDriver(assignedDriver);
        ride.setStatus(RideStatus.ASSIGNED);

        rideRepository.save(ride);

        return ride;
    }

    public FareReceipt completeRide(String rideId) {

        Ride ride = rideRepository.findById(rideId);

        if (ride == null) {
            throw new RideNotFoundException("Ride not found");
        }

        ride.setStatus(RideStatus.COMPLETED);

        Driver driver = ride.getDriver();

        driver.setAvailable(true);

        driver.setCompletedRides(driver.getCompletedRides() + 1);

        double fare = fareStrategy.calculateFare(ride);

        return new FareReceipt(rideId, fare);
    }

    public List<Ride> getAllRides() {
        return rideRepository.findAll().stream().toList();
    }
}