package com.example.automart.service;

import com.example.automart.model.Car;
import com.example.automart.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {

    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    // Save or add a car
    public Car saveCar(Car car) {
        return carRepository.save(car);
    }

    // Get all cars by seller ID
    public List<Car> getCarsBySellerId(Long sellerId) {
        return carRepository.findBySellerId(sellerId);
    }

    // Get all cars (optional, can be used for admin)
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    // Get all pending cars (for admin dashboard)
    public List<Car> getPendingCars() {
        return carRepository.findByStatus("Pending");
    }

    // Get car by ID (for approving a car)
    public Car getCarById(Long id) {
        return carRepository.findById(id).orElse(null);
    }


    // Optional alias
    public Car addCar(Car car) {
        return carRepository.save(car);
    }

    public List<Car> getApprovedCars() {
        return carRepository.findByStatus("Approved");
    }

}
