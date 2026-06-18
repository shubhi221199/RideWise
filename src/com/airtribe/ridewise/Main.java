package com.airtribe.ridewise;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.repository.DriverRepository;
import com.airtribe.ridewise.repository.RideRepository;
import com.airtribe.ridewise.repository.RiderRepository;
import com.airtribe.ridewise.service.DriverService;
import com.airtribe.ridewise.service.RideService;
import com.airtribe.ridewise.service.RiderService;
import com.airtribe.ridewise.strategy.fare.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.fare.FareStrategy;
import com.airtribe.ridewise.strategy.matching.NearestDriverStrategy;
import com.airtribe.ridewise.strategy.matching.RideMatchingStrategy;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        RiderRepository riderRepository = new RiderRepository();
        DriverRepository driverRepository = new DriverRepository();
        RideRepository rideRepository = new RideRepository();

        RiderService riderService = new RiderService(riderRepository);

        DriverService driverService = new DriverService(driverRepository);

        RideMatchingStrategy matchingStrategy = new NearestDriverStrategy();

        FareStrategy fareStrategy = new DefaultFareStrategy();

        RideService rideService = new RideService(rideRepository, driverRepository, matchingStrategy, fareStrategy);

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== RIDEWISE =====");
            System.out.println("1. Add Rider");
            System.out.println("2. Add Driver");
            System.out.println("3. View Available Drivers");
            System.out.println("4. Request Ride");
            System.out.println("5. Complete Ride");
            System.out.println("6. View Rides");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");

            try {

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1 -> {


                        System.out.print("Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Location: ");
                        double location = Double.parseDouble(scanner.nextLine());

                        riderService.registerRider(name, location);
                        Rider rider = riderService.registerRider(name, location);

                        System.out.println("Rider registered successfully.");

                        System.out.println("Generated Rider ID: " + rider.getId());
                    }

                    case 2 -> {


                        System.out.print("Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Location: ");
                        double location = Double.parseDouble(scanner.nextLine());

                        driverService.registerDriver(name, location);

                        System.out.println("Driver registered successfully.");
                    }

                    case 3 -> {

                        List<Driver> drivers = driverService.getAvailableDrivers();

                        if (drivers.isEmpty()) {
                            System.out.println("No available drivers.");
                        } else {

                            for (Driver driver : drivers) {

                                System.out.println(driver.getId() + " | " + driver.getName() + " | Location: " + driver.getCurrentLocation());
                            }
                        }
                    }

                    case 4 -> {

                        System.out.print("Rider ID: ");
                        String riderId = scanner.nextLine();

                        Rider rider = riderService.getRider(riderId);

                        if (rider == null) {

                            System.out.println("Rider not found.");
                            break;
                        }

                        System.out.print("Distance (KM): ");

                        double distance = Double.parseDouble(scanner.nextLine());

                        Ride ride = rideService.requestRide(rider, distance);

                        System.out.println("Ride Assigned Successfully");

                        System.out.println("Ride ID : " + ride.getId());

                        System.out.println("Driver : " + ride.getDriver().getName());
                    }

                    case 5 -> {

                        System.out.print("Ride ID: ");

                        String rideId = scanner.nextLine();

                        FareReceipt receipt = rideService.completeRide(rideId);

                        System.out.println("Ride Completed");

                        System.out.println("Fare : ₹" + receipt.getAmount());
                    }

                    case 6 -> {

                        List<Ride> rides = rideService.getAllRides();

                        if (rides.isEmpty()) {

                            System.out.println("No rides found.");
                        } else {

                            for (Ride ride : rides) {

                                System.out.println("RideId: " + ride.getId() + " | Rider: " + ride.getRider().getName() + " | Driver: " + ride.getDriver().getName() + " | Status: " + ride.getStatus());
                            }
                        }
                    }

                    case 7 -> {

                        System.out.println("Thank you for using RideWise!");
                        return;
                    }

                    default -> System.out.println("Invalid choice.");
                }

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}