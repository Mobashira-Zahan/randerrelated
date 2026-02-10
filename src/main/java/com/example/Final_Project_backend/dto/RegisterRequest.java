package com.example.Final_Project_backend.dto;

import lombok.Data;

@Data

public class RegisterRequest {
    private String username;
    private String email;
    private String password;
}
