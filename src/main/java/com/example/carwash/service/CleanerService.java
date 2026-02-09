package com.example.carwash.service;

import com.example.carwash.model.Cleaner;

import java.util.List;

public interface CleanerService {

    Cleaner addCleaner(Cleaner cleaner);

    List<Cleaner> getAllCleaners();

    List<Cleaner> getCleanersByPincode(String pincode);
}