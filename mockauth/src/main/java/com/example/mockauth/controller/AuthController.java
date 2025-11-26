package com.example.mockauth.controller;

import com.example.mockauth.model.LoginRequest;
import com.example.mockauth.service.AuthService;   // ✅ MISSING IMPORT (very important)
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/apg/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request,
                                   @RequestHeader(value = "apikey", required = false) String apikey) {

        // ✅ Check API key
        if (apikey == null || !apikey.equals("12e2435")) {
            return ResponseEntity.status(401).body("Invalid API key");
        }

        Object result = authService.login(request);

        if (result instanceof ResponseEntity) {
            return (ResponseEntity<?>) result;
        }

        return ResponseEntity.ok(result);
    }
}
