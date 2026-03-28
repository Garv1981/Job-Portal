package com.job_portal.user_service.dto;

//public class ChangePasswordRequest {
//}
//
//package com.job_portal.user_service.dto;

import lombok.Data;

@Data
public class ChangePasswordRequest {

    private String oldPassword;
    private String newPassword;
}