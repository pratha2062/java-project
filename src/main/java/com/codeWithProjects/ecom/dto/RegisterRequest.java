package com.codeWithProjects.ecom.dto;

import com.codeWithProjects.ecom.Model.Role;

public class RegisterRequest {
    private String username;
    private String password;
    private Role role;  // This should be Role type, not String

    public RegisterRequest() {}

    public RegisterRequest(String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}