package com.uber.service;

import com.uber.dao.RiderDAO;
import com.uber.model.Location;
import com.uber.model.Rider;

public class RiderService {

    private RiderDAO riderDAO = new RiderDAO();

    // Register a new rider
    public void registerRider(Rider rider) {
        riderDAO.addRider(rider);
    }

    // Get rider by ID
    public Rider getRider(int riderId) {
        return riderDAO.getRider(riderId);
    }

    // Update rider location
    public void updateLocation(int riderId, Location newLocation) {
        Rider rider = riderDAO.getRider(riderId);
        if (rider != null) {
            rider.setLocation(newLocation);
        } else {
            System.out.println("Rider not found!");
        }
    }
}
