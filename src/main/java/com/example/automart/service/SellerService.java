package com.example.automart.service;

import com.example.automart.model.Seller;

import java.util.List;

public interface SellerService {
    Seller login(String email, String password);
    Seller register(Seller seller);
    boolean existsByEmail(String email);

    // ✅ New method to fetch seller by ID
    Seller getSellerById(Long id);
    // in SellerService.java
    List<Seller> getAllSellers();

}
