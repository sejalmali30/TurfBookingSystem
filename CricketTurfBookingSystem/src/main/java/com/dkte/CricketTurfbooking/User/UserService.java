package com.dkte.CricketTurfbooking.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void registerUser(RegistrationForm form) {
        UserEntity user = new UserEntity();

        user.setFullName(form.getFullName());
        user.setUsername(form.getUsername());
        user.setEmail(form.getEmail());
        user.setPhoneNumber(form.getPhoneNumber());
        user.setPassword(form.getPassword()); // 🔐 In real app, hash password
        user.setUserRole(form.getUserRole());

        userRepository.save(user);
    }
}
