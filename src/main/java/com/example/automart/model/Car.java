package com.example.automart.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cars")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long sellerId; // link car with seller

    private String brand;
    private String model;
    private String fuel;
    private Double price;

    private String status = "Pending"; // default status

    @Column(updatable = false)
    private LocalDateTime dateAdded = LocalDateTime.now(); // new field

    // Default constructor
    public Car() {}

    // Parameterized constructor (optional)
    public Car(Long sellerId, String brand, String model, String fuel, Double price) {
        this.sellerId = sellerId;
        this.brand = brand;
        this.model = model;
        this.fuel = fuel;
        this.price = price;
    }

    // Getters and Setters
    public Long getId() { return id; }

    public Long getSellerId() { return sellerId; }
    public void setSellerId(Long sellerId) { this.sellerId = sellerId; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getFuel() { return fuel; }
    public void setFuel(String fuel) { this.fuel = fuel; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getDateAdded() { return dateAdded; }
    public void setDateAdded(LocalDateTime dateAdded) { this.dateAdded = dateAdded; }
}
