package com.airtribe.ridewise.model;

public class Driver {

    private String id;
    private String name;
    private double currentLocation;
    private boolean available;
    private int completedRides;

    public Driver(
            String id,
            String name,
            double currentLocation) {

        this.id = id;
        this.name = name;
        this.currentLocation = currentLocation;
        this.available = true;
        this.completedRides = 0;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCurrentLocation() {
        return currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }

    public int getCompletedRides() {
        return completedRides;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCurrentLocation(double currentLocation) {
        this.currentLocation = currentLocation;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setCompletedRides(int completedRides) {
        this.completedRides = completedRides;
    }
}