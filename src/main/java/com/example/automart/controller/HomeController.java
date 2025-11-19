package com.example.automart.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Home page
    @GetMapping({"/", "/home"})
    public String homePage() {
        return "home";   // Points to templates/home.html
    }

    // About page (optional)
    @GetMapping("/about")
    public String aboutPage() {
        return "about/about";  // templates/about/about.html
    }

    // About page (optional)
    @GetMapping("/contact")
    public String contactPage() {
        return "contact/contact";  // templates/about/about.html
    }


}
