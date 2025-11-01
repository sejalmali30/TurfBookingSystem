package com.dkte.CricketTurfbooking.User;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    // You can add custom methods later like findByEmail, findByUsername, etc.
}
