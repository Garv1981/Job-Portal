package com.job_portal.auth_service.dto;

import lombok.Data;

@Data
public class UserAuthResponse {

    private Long id;
    private String email;
    private String password; // ✅ needed for login
    private String role;
}