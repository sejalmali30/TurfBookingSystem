package com.dkte.CricketTurfbooking.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // ✅ Show registration form
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("registrationForm", new RegistrationForm());
        return "registration";
    }

    // ✅ Handle form submission
    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("registrationForm") RegistrationForm form,
                               BindingResult result,
                               Model model) {

        // Password match validation
        if (!form.getPassword().equals(form.getCpassword())) {
            result.rejectValue("cpassword", "PasswordMismatch", "Passwords do not match.");
        }

        // Handle validation errors
        if (result.hasErrors()) {
            return "registration";
        }

        // Convert form to entity
        UserEntity user = new UserEntity();
        user.setFullName(form.getFullName());
        user.setUsername(form.getUsername());
        user.setEmail(form.getEmail());
        user.setPhoneNumber(form.getPhoneNumber());
        user.setPassword(form.getPassword());
        user.setUserRole(form.getUserRole());

        // Save to DB
        userRepository.save(user);

        model.addAttribute("message", "Registration successful!");
        return "login"; // redirect to login.html
    }

    // ✅ Optional: Login page
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
}
