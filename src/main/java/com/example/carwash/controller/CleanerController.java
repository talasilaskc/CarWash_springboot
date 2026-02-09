package com.example.carwash.controller;

import com.example.carwash.model.Cleaner;
import com.example.carwash.repository.CleanerRepository;
import org.springframework.web.bind.annotation.*;
import com.example.carwash.model.Customer;

import java.util.List;

@RestController
@RequestMapping("/cleaners")
public class CleanerController {

    private final CleanerRepository cleanerRepository;

    public CleanerController(CleanerRepository cleanerRepository) {
        this.cleanerRepository = cleanerRepository;
    }

    // Add cleaner
    @PostMapping
    public Cleaner addCleaner(@RequestBody Cleaner cleaner) {
        return cleanerRepository.save(cleaner);
    }

    // Get all cleaners
    @GetMapping
    public List<Cleaner> getAllCleaners() {
        return cleanerRepository.findAll();
    }

    // Get cleaners by pincode
    @GetMapping("/pincode/{pincode}")
    public List<Cleaner> getCleanersByPincode(@PathVariable String pincode) {
        return cleanerRepository.findByPincodeAndAvailableTrue(pincode);
    }
}
