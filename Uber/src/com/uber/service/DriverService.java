package com.uber.service;

import com.uber.dao.DriverDAO;
import com.uber.model.Driver;
import com.uber.model.Location;

public class DriverService {
    private DriverDAO dao = new DriverDAO();

    public void registerDriver(Driver driver) {
        dao.addDriver(driver);
    }

    public void updateLocation(int driverId, Location newLoc) {
        for (Driver d : dao.getAllDrivers()) {
            if (d.getId() == driverId) {
                d.setLocation(newLoc);
            }
        }
    }

    public void setAvailability(int driverId, boolean status) {
        for (Driver d : dao.getAllDrivers()) {
            if (d.getId() == driverId) d.setAvailable(status);
        }
    }

    public Driver findNearestDriver(Location riderLoc) {
        Driver nearest = null;
        double minDistance = Double.MAX_VALUE;

        for (Driver d : dao.getAllDrivers()) {
            if (d.isAvailable()) {
                double dist = d.getLocation().distance(riderLoc);
                if (dist < minDistance) {
                    minDistance = dist;
                    nearest = d;
                }
            }
        }
        return nearest;
    }
}