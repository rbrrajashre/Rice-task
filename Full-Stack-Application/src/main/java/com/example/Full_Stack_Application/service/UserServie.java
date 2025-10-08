package com.example.Full_Stack_Application.service;

import com.example.Full_Stack_Application.dto.RegisterDto;
import com.example.Full_Stack_Application.entity.AppUser;

import java.util.Optional;

public interface UserServie {

  AppUser register(RegisterDto dto);

   AppUser findByUsername(String username);
}
