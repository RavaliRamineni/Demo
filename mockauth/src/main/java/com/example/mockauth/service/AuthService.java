package com.example.mockauth.service;

import com.example.mockauth.model.LoginRequest;

public interface AuthService {
    Object login(LoginRequest request);
}
