package com.example.travelplanner.service;

import com.example.travelplanner.model.Destination;
import com.example.travelplanner.repository.DestinationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class DestinationService {
@Autowired
private DestinationRepository repo;

    public List<Destination> getAll() {
        return repo.findAll();
    }

    public List<Destination> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public Destination addDestination(Destination d) {
        return repo.save(d);
    }
}
