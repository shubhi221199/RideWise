package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.repository.DriverRepository;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.List;

public class DriverService {

    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {

        this.driverRepository = driverRepository;
    }

    public void registerDriver(String name, double location) {

        Driver driver = new Driver(IdGenerator.generateId(), name, location);

        driverRepository.save(driver);
    }

    public Driver getDriver(String id) {
        return driverRepository.findById(id);
    }

    public void updateAvailability(String driverId, boolean available) {

        Driver driver = driverRepository.findById(driverId);

        if (driver != null) {
            driver.setAvailable(available);
        }
    }

    public List<Driver> getAvailableDrivers() {

        return driverRepository.findAll().stream().filter(Driver::isAvailable).toList();
    }
}