package com.example.automart.controller;

import com.example.automart.model.Car;
import com.example.automart.model.BuyRequest;
import com.example.automart.service.CarService;
import com.example.automart.service.BuyRequestService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/buy")
public class BuyController {

    private final CarService carService;
    private final BuyRequestService buyRequestService;

    public BuyController(CarService carService, BuyRequestService buyRequestService) {
        this.carService = carService;
        this.buyRequestService = buyRequestService;
    }

    // 1️⃣ Show all approved cars
    @GetMapping("/cars")
    public String showCars(Model model) {
        List<Car> approvedCars = carService.getApprovedCars(); // make sure method exists
        model.addAttribute("carsList", approvedCars);
        return "buy/buy-cars";
    }

    // 2️⃣ Show buy form
    @GetMapping("/form/{id}")
    public String showBuyForm(@PathVariable Long id, Model model) {
        Car car = carService.getCarById(id);
        BuyRequest request = new BuyRequest();
        request.setCarId(car.getId());
        request.setCarName(car.getBrand() + " " + car.getModel());
        request.setCarPrice(car.getPrice());
        request.setStatus("Pending"); // default status

        model.addAttribute("request", request);
        return "buy/buy-form";
    }

    // 3️⃣ Submit buy request and go to thank-you page
    @PostMapping("/submit")
    public String submitBuyRequest(@ModelAttribute BuyRequest request, Model model) {
        // Save request to DB
        buyRequestService.saveRequest(request);

        // Pass amount, buyer name, and request id to thank-you page
        model.addAttribute("amount", request.getCarPrice());
        model.addAttribute("buyerName", request.getBuyerName());
        model.addAttribute("buyRequestId", request.getId());
        return "buy/thank-you";
    }

    // 4️⃣ Handle Razorpay payment success
    @PostMapping("/payment-success")
    @ResponseBody
    public String paymentSuccess(@RequestBody Map<String, Object> data) {
        Long buyRequestId = Long.valueOf(data.get("buyRequestId").toString());
        String paymentId = data.get("paymentId").toString();

        BuyRequest request = buyRequestService.getById(buyRequestId);
        if (request != null) {
            request.setStatus("Paid");
            request.setPaymentId(paymentId);
            buyRequestService.saveRequest(request);
        }

        return "success";
    }

    // 5️⃣ Optional: Payment success page
    @GetMapping("/payment-success-page")
    public String paymentSuccessPage() {
        return "buy/payment-success";
    }
}
