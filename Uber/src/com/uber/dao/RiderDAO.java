package com.uber.dao;

import com.uber.model.Rider;
import java.util.*;

public class RiderDAO {
    private Map<Integer, Rider> riders = new HashMap<>();

    public void addRider(Rider r) {
        riders.put(r.getId(), r);
    }

    public Rider getRider(int id) {
        return riders.get(id);
    }
}