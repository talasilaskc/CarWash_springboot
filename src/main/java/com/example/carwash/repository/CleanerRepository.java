package com.example.carwash.repository;

import com.example.carwash.model.Cleaner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CleanerRepository extends JpaRepository<Cleaner, Long> {

    // Find cleaners by pincode
    List<Cleaner> findByPincode(String pincode);

    List<Cleaner> findByPincodeAndAvailableTrue(String pincode);
}