package com.example.Ekart_User.service;

import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private String username;

    public AuthResponse(String token, String username) {
        this.token = token;
        this.username = username;
    }
}