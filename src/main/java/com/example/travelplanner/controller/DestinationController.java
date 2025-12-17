package com.example.travelplanner.controller;

import com.example.travelplanner.model.Destination;
import com.example.travelplanner.service.DestinationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/destinations")
@CrossOrigin("*")

public class DestinationController {

    @Autowired
    private DestinationService service;

    @GetMapping
    public List<Destination> getAll() {
        return service.getAll();
    }

    @GetMapping("/category/{category}")
    public List<Destination> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @PostMapping
    public Destination create(@RequestBody Destination d) {
        return service.addDestination(d);
    }

}
