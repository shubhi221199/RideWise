package com.airtribe.ridewise.strategy.matching;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.util.LocationUtil;

import java.util.Comparator;
import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy {

    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {

        return drivers.stream().filter(Driver::isAvailable).min(Comparator.comparingDouble(driver -> LocationUtil.calculateDistance(driver.getCurrentLocation(), rider.getLocation()))).orElse(null);
    }
}