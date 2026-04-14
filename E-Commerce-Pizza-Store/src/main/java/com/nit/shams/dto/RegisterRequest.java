package com.nit.shams.dto;

import com.nit.shams.model.enums.Role;

import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
    private String name;
    private String phone;
    private String address;
    private Role role = Role.CUSTOMER;  // default
}
