package com.example.automart.controller;

import com.example.automart.model.Car;
import com.example.automart.model.Seller;
import com.example.automart.model.BuyRequest;
import com.example.automart.service.CarService;
import com.example.automart.service.SellerService;
import com.example.automart.service.BuyRequestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin")
public class ReportController {

    private final CarService carService;
    private final SellerService sellerService;
    private final BuyRequestService buyRequestService;

    public ReportController(CarService carService, SellerService sellerService, BuyRequestService buyRequestService) {
        this.carService = carService;
        this.sellerService = sellerService;
        this.buyRequestService = buyRequestService;
    }

    @GetMapping("/report")
    public String generateReport(Model model) {

        // Fetch all data
        List<Car> cars = carService.getAllCars();
        List<Seller> sellers = sellerService.getAllSellers();
        List<BuyRequest> buyRequests = buyRequestService.getAllRequests();

        // Map cars to include sellerName (if only sellerId available)
        List<Map<String, Object>> carsWithSellerName = cars.stream().map(car -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", car.getId());
            map.put("brand", car.getBrand());
            map.put("model", car.getModel());
            map.put("fuel", car.getFuel());
            map.put("price", car.getPrice());
            map.put("status", car.getStatus());
            map.put("dateAdded", car.getDateAdded());

            // Get seller name
            Seller seller = sellerService.getSellerById(car.getSellerId());
            map.put("sellerName", seller != null ? seller.getName() : "Unknown");

            return map;
        }).collect(Collectors.toList());

        model.addAttribute("cars", carsWithSellerName);
        model.addAttribute("sellers", sellers);
        model.addAttribute("buyRequests", buyRequests);

        // Summary counts
        model.addAttribute("totalCars", cars.size());
        model.addAttribute("approvedCars", cars.stream().filter(c -> "Approved".equalsIgnoreCase(c.getStatus())).count());
        model.addAttribute("pendingCars", cars.stream().filter(c -> "Pending".equalsIgnoreCase(c.getStatus())).count());
        model.addAttribute("totalSellers", sellers.size());
        model.addAttribute("totalBuyRequests", buyRequests.size());

        return "admin/admin-report";
    }
}
