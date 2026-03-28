package com.job_portal.auth_service.dto;

import lombok.Data;

//public class VerifyOtpRequest {
//}

@Data
public class VerifyOtpRequest {
    private String email;
    private String otp;
}