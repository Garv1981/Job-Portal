package com.job_portal.auth_service.dto;

import lombok.Data;

//public class ResetPasswordRequest {
//}

@Data
public class ResetPasswordRequest {
    private String resetToken;
    private String newPassword;
    private String confirmPassword;
}