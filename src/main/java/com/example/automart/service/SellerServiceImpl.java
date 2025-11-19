package com.example.automart.service;

import com.example.automart.model.Seller;
import com.example.automart.repository.SellerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SellerServiceImpl implements SellerService {

    private final SellerRepository sellerRepository;

    public SellerServiceImpl(SellerRepository sellerRepository) {
        this.sellerRepository = sellerRepository;
    }

    @Override
    public Seller login(String email, String password) {
        return sellerRepository.findByEmailAndPassword(email, password).orElse(null);
    }

    @Override
    public Seller register(Seller seller) {
        return sellerRepository.save(seller);
    }

    @Override
    public boolean existsByEmail(String email) {
        return sellerRepository.existsByEmail(email);
    }

    @Override
    public Seller getSellerById(Long id) {
        return sellerRepository.findById(id).orElse(null);
    }
    @Override
    public List<Seller> getAllSellers() {
        return sellerRepository.findAll();
    }

}
