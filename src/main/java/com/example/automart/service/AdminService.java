package com.example.automart.service;

import com.example.automart.model.Admin;
import com.example.automart.repository.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    // Save admin if not exists, else return existing
    public Admin saveOrGetAdmin(String email, String password) {
        Optional<Admin> existingAdmin = adminRepository.findByEmailAndPassword(email, password);
        return existingAdmin.orElseGet(() -> adminRepository.save(new Admin(email, password)));
    }
}
