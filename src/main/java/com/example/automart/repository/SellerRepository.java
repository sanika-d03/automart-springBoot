package com.example.automart.repository;

import com.example.automart.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SellerRepository extends JpaRepository<Seller, Long> {

    // Find by email and password for login
    Optional<Seller> findByEmailAndPassword(String email, String password);

    // Check if email exists
    Optional<Seller> findByEmail(String email);

    // ✅ You can also add existsByEmail if you like
    boolean existsByEmail(String email);
}
