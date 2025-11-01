package com.dkte.CricketTurfbooking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController {

    // Redirect root URL to registration page
    @GetMapping("/")
    public String homeRedirect() {
        return "redirect:/register";
    }
}
