package com.job_portal.user_service.dto;

//public class UserAuthResponse {
//}

import lombok.Data;

@Data
public class UserAuthResponse {

    private Long id;
    private String email;
    private String password; // ✅ ONLY here
    private String role;
}