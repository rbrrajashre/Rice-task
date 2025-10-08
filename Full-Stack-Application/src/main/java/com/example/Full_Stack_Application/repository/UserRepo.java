package com.example.Full_Stack_Application.repository;

import com.example.Full_Stack_Application.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<AppUser,Long> {

    Optional<AppUser> findByUsername(String username);
    boolean existsByUsername(String username);
}
