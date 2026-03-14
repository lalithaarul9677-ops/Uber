package com.uber.service;

import java.util.List;

import com.uber.dao.TripDAO;
import com.uber.model.*;

public class TripService {

    private TripDAO tripDAO = new TripDAO();
    private DriverService driverService = new DriverService();
    private static int tripIdCounter = 1;

    public Trip bookRide(Rider rider, Location dest) {
        Driver nearest = driverService.findNearestDriver(rider.getLocation());

        if (nearest == null) {
            System.out.println("No drivers available!");
            return null;
        }

        nearest.setAvailable(false);
        Trip trip = new Trip(tripIdCounter++, rider, nearest, rider.getLocation(), dest);
        trip.setFare(calculateFare(trip));

        tripDAO.saveTrip(trip);
        return trip;
    }

    public double calculateFare(Trip trip) {
        double distance = trip.getSrc().distance(trip.getDest());
        return distance * 10;
    }

    public void endTrip(Trip trip) {
        trip.setEndTime(java.time.LocalDateTime.now());
        trip.getDriver().setAvailable(true);
    }

    // NEW: Get trip history of a rider
    public List<Trip> getTripsByRider(int riderId) {
        return tripDAO.getTripsByRider(riderId);
    }
}
