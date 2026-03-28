package com.job_portal.auth_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//public class ResetTokenResponse {
//}

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResetTokenResponse {
    private String resetToken;
}