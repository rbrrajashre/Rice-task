package com.example.Full_Stack_Application.dto;

import lombok.Data;

@Data
public class RegisterDto {

    private String username;
    private String email;
    private String password;
    private String role;
}
