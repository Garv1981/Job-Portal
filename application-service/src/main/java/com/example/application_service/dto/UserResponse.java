package com.example.application_service.dto;

//public class UserResponse {
//}
//
//package com.job_portal.application_service.dto;

import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String role;
}