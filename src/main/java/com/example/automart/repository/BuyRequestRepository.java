package com.example.automart.repository;

import com.example.automart.model.BuyRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BuyRequestRepository extends JpaRepository<BuyRequest, Long> {
}
