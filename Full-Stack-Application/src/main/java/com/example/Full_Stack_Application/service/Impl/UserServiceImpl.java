package com.example.Full_Stack_Application.service.Impl;

import com.example.Full_Stack_Application.dto.RegisterDto;
import com.example.Full_Stack_Application.entity.AppUser;
import com.example.Full_Stack_Application.repository.UserRepo;
import com.example.Full_Stack_Application.service.UserServie;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserServie {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public AppUser register(RegisterDto dto) {
        if (userRepo.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        AppUser user = new AppUser();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        String role = dto.getRole() == null || dto.getRole().isBlank() ? "ROLE_USER" : ("ROLE_" + dto.getRole().toUpperCase());
        user.setRole(role);
        return userRepo.save(user);
    }

    public AppUser findByUsername(String username) {
        return userRepo.findByUsername(username)
                .orElse(null);  // or throw new UsernameNotFoundException("User not found")
    }
}
