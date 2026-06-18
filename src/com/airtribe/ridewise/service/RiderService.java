package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.repository.RiderRepository;
import com.airtribe.ridewise.util.IdGenerator;

public class RiderService {

    private final RiderRepository riderRepository;

    public RiderService(RiderRepository riderRepository) {
        this.riderRepository = riderRepository;
    }

    public Rider registerRider(String name, double location) {

        Rider rider = new Rider(IdGenerator.generateId(), name, location);

        riderRepository.save(rider);

        return rider;
    }

    public Rider getRider(String id) {
        return riderRepository.findById(id);
    }
}