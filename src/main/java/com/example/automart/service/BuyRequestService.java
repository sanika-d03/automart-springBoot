package com.example.automart.service;

import com.example.automart.model.BuyRequest;
import com.example.automart.repository.BuyRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BuyRequestService {

    private final BuyRequestRepository buyRequestRepository;

    public BuyRequestService(BuyRequestRepository buyRequestRepository) {
        this.buyRequestRepository = buyRequestRepository;
    }

    public BuyRequest saveRequest(BuyRequest request) {
        return buyRequestRepository.save(request);
    }

    // ✅ Existing method: fetch all buy requests
    public List<BuyRequest> getAllRequests() {
        return buyRequestRepository.findAll();
    }

    // ✅ New method: fetch buy request by ID (for payment success)
    public BuyRequest getById(Long id) {
        Optional<BuyRequest> optional = buyRequestRepository.findById(id);
        return optional.orElse(null);
    }
}
