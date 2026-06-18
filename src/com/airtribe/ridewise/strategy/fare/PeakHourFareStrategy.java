package com.airtribe.ridewise.strategy.fare;

import com.airtribe.ridewise.model.Ride;

public class PeakHourFareStrategy implements FareStrategy {

    private static final double SURGE_MULTIPLIER = 1.5;

    @Override
    public double calculateFare(Ride ride) {

        double baseFare =
                50 + (ride.getDistance() * 10);

        return baseFare * SURGE_MULTIPLIER;
    }
}