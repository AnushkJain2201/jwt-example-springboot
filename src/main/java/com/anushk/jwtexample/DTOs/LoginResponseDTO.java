package com.anushk.jwtexample.DTOs;

import com.anushk.jwtexample.entities.UserDetail;

public class LoginResponseDTO {
    private String token;
    private Integer id;
    private String email;
    private String role;
    private UserDetail userDetail;

    public LoginResponseDTO() {
        // Default constructor
    }

    public LoginResponseDTO(String token, Integer id, String email, String role, UserDetail userDetail) {
        this.token = token;
        this.id = id;
        this.email = email;
        this.role = role;
        this.userDetail = userDetail;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public UserDetail getUserDetail() {
        return userDetail;
    }

    public void setUserDetail(UserDetail userDetail) {
        this.userDetail = userDetail;
    }
}
