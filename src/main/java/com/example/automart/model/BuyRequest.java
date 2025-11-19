package com.example.automart.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "buy_requests")
public class BuyRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String buyerName;
    private String address;
    private String mobile;

    private Long carId;
    private String carName;
    private Double carPrice;

    private String status = "Pending"; // default status
    private String paymentId; // Razorpay payment ID

    @Column(updatable = false)
    private LocalDateTime registrationDate = LocalDateTime.now(); // new field

    // Default constructor
    public BuyRequest() {}

    // Getters and Setters
    public Long getId() { return id; }

    public String getBuyerName() { return buyerName; }
    public void setBuyerName(String buyerName) { this.buyerName = buyerName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public Long getCarId() { return carId; }
    public void setCarId(Long carId) { this.carId = carId; }

    public String getCarName() { return carName; }
    public void setCarName(String carName) { this.carName = carName; }

    public Double getCarPrice() { return carPrice; }
    public void setCarPrice(Double carPrice) { this.carPrice = carPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }
}
