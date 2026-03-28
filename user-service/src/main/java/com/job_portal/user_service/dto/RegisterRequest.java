package com.job_portal.user_service.dto;

import lombok.Data;

//public class RegisterRequest {
//}

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private String phone;
    private String role;
}