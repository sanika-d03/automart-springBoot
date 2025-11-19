package com.example.automart.repository;

import com.example.automart.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {

    // Get all cars by seller
    List<Car> findBySellerId(Long sellerId);

    // Get cars by status (Pending / Approved)
    List<Car> findByStatus(String status);
}
