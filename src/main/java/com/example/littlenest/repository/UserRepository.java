package com.example.littlenest.repository;

import com.example.littlenest.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username); // Find users by username
}
