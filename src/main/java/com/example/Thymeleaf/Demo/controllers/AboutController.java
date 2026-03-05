package com.example.Thymeleaf.Demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {

    @GetMapping("/about") // Set base path to localhost:8080/about 
    public String getAboutPage() {
        return "about"; // Points to about.html in the templates folder 
    }
}