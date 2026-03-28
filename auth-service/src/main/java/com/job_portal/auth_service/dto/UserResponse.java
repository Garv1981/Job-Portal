package com.job_portal.auth_service.dto;

//public class UserResponse {
//}

import lombok.Data;

//@Data
//public class UserResponse {
//
//    private Long id;
//    private String name;
//    private String email;
//    private String phone;
//}

//@Data
//public class UserResponse {
//    private String email;
//    private String password;
//    private String role;
//    private boolean emailVerified;
//}

//package com.job_portal.auth_service.dto;

import lombok.Data;

@Data
public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String role;
}