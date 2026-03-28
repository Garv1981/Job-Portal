package com.job_portal.auth_service.dto;

import lombok.Data;

//public class UserRequest {
//}

@Data
public class UserRequest {
    private String name;
//    private String email;
    private String phone;
}