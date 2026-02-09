package com.example.carwash.service;

import com.example.carwash.model.Cleaner;
import com.example.carwash.repository.CleanerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CleanerServiceImpl implements CleanerService {

    private final CleanerRepository cleanerRepository;

    public CleanerServiceImpl(CleanerRepository cleanerRepository) {
        this.cleanerRepository = cleanerRepository;
    }

    @Override
    public Cleaner addCleaner(Cleaner cleaner) {
        return cleanerRepository.save(cleaner);
    }

    @Override
    public List<Cleaner> getAllCleaners() {
        return cleanerRepository.findAll();
    }

    @Override
    public List<Cleaner> getCleanersByPincode(String pincode) {
        return cleanerRepository.findByPincodeAndAvailableTrue(pincode);
    }

}