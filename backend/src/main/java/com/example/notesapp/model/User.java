package com.example.notesapp.model;

public class User {
    private String email;
    private String role;
    private String tenant;

    public User(String email, String role, String tenant) {
        this.email = email;
        this.role = role;
        this.tenant = tenant;
    }

    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getTenant() { return tenant; }
}
