package com.dkte.CricketTurfbooking.controller;

import com.dkte.CricketTurfbooking.User.RegistrationForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MyController {

    // ✅ Default route - redirects root URL to the registration page
    @GetMapping("/")
    public String homeRedirect() {
        return "redirect:/register";
    }

    // ✅ Show the registration page
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("registrationForm", new RegistrationForm());
        return "registration"; // maps to templates/registration.html
    }

    // ✅ Handle form submission
    @PostMapping("/register")
    public String registerUser(
            @Valid @ModelAttribute("registrationForm") RegistrationForm form,
            BindingResult result,
            Model model) {

        // --- Password match validation ---
        if (!form.getPassword().equals(form.getCpassword())) {
            result.rejectValue("cpassword", "PasswordMismatch", "Passwords do not match.");
        }

        // --- Validation errors ---
        if (result.hasErrors()) {
            return "registration";
        }

        // --- Registration success (you can connect DB/service later) ---
        System.out.println("✅ Registration successful for: " + form.getUsername());

        // Redirect to login page after success (make sure login.html exists)
        return "redirect:/login";
    }

    // ✅ Optional: simple login page (prevents 404 after redirect)
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // create templates/login.html if not already
    }
}
