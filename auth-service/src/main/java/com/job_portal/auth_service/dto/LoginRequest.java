package com.job_portal.auth_service.dto;

//public class LoginRequest {
//}

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}