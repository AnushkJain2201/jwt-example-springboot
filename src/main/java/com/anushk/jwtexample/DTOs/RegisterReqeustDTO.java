package com.anushk.jwtexample.DTOs;

import com.anushk.jwtexample.entities.UserDetail;
import com.anushk.jwtexample.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class RegisterReqeustDTO {
    private String email;
    private String password;
    private Role role;
    private UserDetailRegisterRequestDTO userDetailRegisterRequestDTO;

    public RegisterReqeustDTO() {

    }

    public RegisterReqeustDTO(String email, String password, Role role,
            UserDetailRegisterRequestDTO userDetailRegisterRequestDTO) {
        this.email = email;
        this.password = password;
        this.role = role;
        this.userDetailRegisterRequestDTO = userDetailRegisterRequestDTO;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public UserDetailRegisterRequestDTO getUserDetailRegisterRequestDTO() {
        return userDetailRegisterRequestDTO;
    }

    public void setUserDetailRegisterRequestDTO(UserDetailRegisterRequestDTO userDetailRegisterRequestDTO) {
        this.userDetailRegisterRequestDTO = userDetailRegisterRequestDTO;
    }
}
