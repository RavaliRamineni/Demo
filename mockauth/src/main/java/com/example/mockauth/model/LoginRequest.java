package com.example.mockauth.model;



public class LoginRequest {
    private String username;
    private String password;
    private String ip_address;
    private String bank_id;

    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getIp_address() { return ip_address; }
    public void setIp_address(String ip_address) { this.ip_address = ip_address; }

    public String getBank_id() { return bank_id; }
    public void setBank_id(String bank_id) { this.bank_id = bank_id; }
}
