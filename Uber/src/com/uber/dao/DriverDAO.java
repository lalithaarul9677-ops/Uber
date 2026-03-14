package com.uber.dao;

import com.uber.model.Driver;
import java.util.*;

public class DriverDAO {
    private Map<Integer, Driver> drivers = new HashMap<>();

    public void addDriver(Driver d) {
        drivers.put(d.getId(), d);
    }

    public List<Driver> getAllDrivers() {
        return new ArrayList<>(drivers.values());
    }
}