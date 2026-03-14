package com.uber.dao;

import com.uber.model.Trip;
import java.util.*;

public class TripDAO {

    private Map<Integer, Trip> trips = new HashMap<>();

    public void saveTrip(Trip t) {
        trips.put(t.getId(), t);
    }

    public List<Trip> getAllTrips() {
        return new ArrayList<>(trips.values());
    }

    // NEW: Get all trips for a specific rider ID
    public List<Trip> getTripsByRider(int riderId) {
        List<Trip> riderTrips = new ArrayList<>();

        for (Trip t : trips.values()) {
            if (t.getRider().getId() == riderId) {
                riderTrips.add(t);
            }
        }

        return riderTrips;
    }
}
