package com.example.automart.controller;

import com.example.automart.model.Car;
import com.example.automart.model.Seller;
import com.example.automart.service.CarService;
import com.example.automart.service.SellerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/seller")
public class SellerController {

    private final SellerService sellerService;
    private final CarService carService;

    public SellerController(SellerService sellerService, CarService carService) {
        this.sellerService = sellerService;
        this.carService = carService;
    }

    // SELLER REGISTER PAGE
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("seller", new Seller());
        return "seller/seller-register";
    }

    @PostMapping("/register")
    public String handleRegister(@ModelAttribute Seller seller, Model model) {
        if (sellerService.existsByEmail(seller.getEmail())) {
            model.addAttribute("error", "Email already exists!");
            return "seller/seller-register";
        }

        sellerService.register(seller);
        model.addAttribute("success", "Registration successful. Please login.");
        return "seller/seller-login";
    }

    // SELLER LOGIN PAGE
    @GetMapping("/login")
    public String loginPage() {
        return "seller/seller-login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String email,
                              @RequestParam String password,
                              HttpSession session,
                              Model model) {

        Seller seller = sellerService.login(email, password);
        if (seller == null) {
            model.addAttribute("error", "Invalid Login Details");
            return "seller/seller-login";
        }

        session.setAttribute("seller", seller);
        return "redirect:/seller/cars";
    }

    // LIST ALL CARS OF SELLER
    @GetMapping("/cars")
    public String sellerCarsList(HttpSession session, Model model) {
        Seller seller = (Seller) session.getAttribute("seller");
        if (seller == null) return "redirect:/seller/login";

        model.addAttribute("carsList", carService.getCarsBySellerId(seller.getId()));
        return "seller/seller-cars-list";
    }

    // ADD CAR - PAGE
    @GetMapping("/add-car")
    public String addCarPage(HttpSession session, Model model) {
        Seller seller = (Seller) session.getAttribute("seller");
        if (seller == null) return "redirect:/seller/login";

        model.addAttribute("car", new Car());
        return "seller/dashboard";
    }

    // ADD CAR - SUBMIT
    @PostMapping("/add-car")
    public String saveNewCar(@ModelAttribute Car car, HttpSession session) {
        Seller seller = (Seller) session.getAttribute("seller");
        if (seller == null) return "redirect:/seller/login";

        car.setSellerId(seller.getId());
        car.setStatus("Pending"); // ✅ Important: default status
        carService.saveCar(car);

        return "redirect:/seller/cars";
    }

    // LOGOUT
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/home";
    }
}
