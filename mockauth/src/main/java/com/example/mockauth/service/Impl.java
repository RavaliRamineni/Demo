package com.example.mockauth.service;


import com.example.mockauth.model.LoginRequest;
import com.example.mockauth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;

@Service

class AuthServiceImpl implements AuthService {

    private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "admin123";

    @Override
    public Object login(LoginRequest request) {
        if (request == null || request.getUsername() == null || request.getPassword() == null
                || request.getUsername().isEmpty() || request.getPassword().isEmpty()) {
            return unauthorizedResponse();
        }

        if (request.getUsername().equals(VALID_USERNAME)
                && request.getPassword().equals(VALID_PASSWORD)) {

            Map<String, Object> user = new LinkedHashMap<>();
            user.put("userId", "TEST2");
            user.put("userType", "1");
            user.put("typeOfAccounts", "C");
            user.put("menuProfile", "RUSER_SB");

            Map<String, Object> response = new LinkedHashMap<>();
            response.put("token_type", "bearer");
            response.put("token", UUID.randomUUID().toString().replace("-", ""));
            response.put("expires_in", 3600);
            response.put("user", user);

            return ResponseEntity.ok(response);
        } else {
            return unauthorizedResponse();
        }
    }

    private ResponseEntity<Map<String, Object>> unauthorizedResponse() {
        Map<String, Object> msg = new LinkedHashMap<>();
        msg.put("message_TYPE", "BE");
        msg.put("messageCode", "100");
        msg.put("messageDesc", "The user is not authorized to perform the action.");

        Map<String, Object> status = new LinkedHashMap<>();
        status.put("message", Collections.singletonList(msg));

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", status);

        return ResponseEntity.status(401).body(response);
    }
}
