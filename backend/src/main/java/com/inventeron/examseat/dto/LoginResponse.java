package com.inventeron.examseat.dto;

import com.inventeron.examseat.model.Role;

public class LoginResponse {
    private String username;
    private Role role;
    private String token;

    public LoginResponse() {}
    public LoginResponse(String username, Role role, String token) {
        this.username = username;
        this.role = role;
        this.token = token;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
}
