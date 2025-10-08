package com.example.Full_Stack_Application.controller;

import com.example.Full_Stack_Application.dto.RegisterDto;
import com.example.Full_Stack_Application.repository.UserRepo;
import com.example.Full_Stack_Application.service.UserServie;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserServie userService;
    private final UserRepo userRepo;


    public AuthController(UserServie userServie, UserServie userServie1, UserServie userService, UserRepo userRepo) {
        this.userService = userService;

      
        this.userRepo = userRepo;
    }

    @GetMapping("/home")
    public String homePage() {
        return "home";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("user", new RegisterDto());
        return "register";
    }
    @PostMapping("/register")
    public String register(@ModelAttribute("user") RegisterDto dto, Model model) {
        if (userRepo.findByUsername(dto.getUsername()).isPresent()) {
            model.addAttribute("error", "Username already exists!");
            return "register"; // show same page with message
        }

        if (dto.getRole() == null || dto.getRole().isBlank())
            dto.setRole("USER");

        userService.register(dto);
        return "redirect:/login?success";
    }
}
