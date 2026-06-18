package com.airtribe.ridewise.repository;

import com.airtribe.ridewise.model.Rider;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class RiderRepository {

    private final Map<String, Rider> riders = new HashMap<>();

    public void save(Rider rider) {
        riders.put(rider.getId(), rider);
    }

    public Rider findById(String id) {
        return riders.get(id);
    }

    public Collection<Rider> findAll() {
        return riders.values();
    }
}