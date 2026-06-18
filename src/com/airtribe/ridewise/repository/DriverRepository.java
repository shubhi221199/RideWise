package com.airtribe.ridewise.repository;

import com.airtribe.ridewise.model.Driver;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class DriverRepository {

    private final Map<String, Driver> drivers = new HashMap<>();

    public void save(Driver driver) {
        drivers.put(driver.getId(), driver);
    }

    public Driver findById(String id) {
        return drivers.get(id);
    }

    public Collection<Driver> findAll() {
        return drivers.values();
    }
}