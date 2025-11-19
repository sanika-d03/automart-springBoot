package com.example.automart.controller;

import com.example.automart.model.Admin;
import com.example.automart.model.Car;
import com.example.automart.model.Seller;
import com.example.automart.service.AdminService;
import com.example.automart.service.CarService;
import com.example.automart.service.SellerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.HashMap;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;
    private final CarService carService;
    private final SellerService sellerService; // ✅ Inject SellerService

    public AdminController(AdminService adminService, CarService carService, SellerService sellerService) {
        this.adminService = adminService;
        this.carService = carService;
        this.sellerService = sellerService; // ✅ Assign it
    }

    // Show login page
    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("user", new Admin());
        return "admin/admin-login";
    }

    // Handle login
    @PostMapping("/login")
    public String login(@ModelAttribute("user") Admin admin, HttpSession session, Model model) {
        String correctEmail = "admin@gmail.com";
        String correctPassword = "12345";

        if(correctEmail.equals(admin.getEmail()) && correctPassword.equals(admin.getPassword())) {
            session.setAttribute("admin", admin); // store admin in session
            return "redirect:/admin/dashboard";
        } else {
            model.addAttribute("error", "Invalid email or password!");
            return "admin/admin-login";
        }
    }


    // Dashboard - list pending cars with seller name
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }

        List<Car> pendingCars = carService.getPendingCars();

        // Map cars to include sellerName
        List<Map<String, Object>> carsWithSellerName = pendingCars.stream().map(car -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", car.getId());
            map.put("brand", car.getBrand());
            map.put("model", car.getModel());
            map.put("fuel", car.getFuel());
            map.put("price", car.getPrice());
            map.put("status", car.getStatus());

            // Fetch seller name using sellerId
            Seller seller = sellerService.getSellerById(car.getSellerId());
            map.put("sellerName", seller != null ? seller.getName() : "Unknown");

            return map;
        }).collect(Collectors.toList());

        model.addAttribute("pendingCars", carsWithSellerName);

        return "admin/admin-dashboard";
    }

    // Approve car
    @GetMapping("/approve-car/{id}")
    public String approveCar(@PathVariable Long id, HttpSession session) {
        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }

        Car car = carService.getCarById(id);
        if (car != null) {
            car.setStatus("Approved");
            carService.saveCar(car);
        }

        return "redirect:/admin/dashboard";
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login";
    }
}
