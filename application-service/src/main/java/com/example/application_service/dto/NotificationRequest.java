package com.example.application_service.dto;

//public class NotificationRequest {
//}
//
//package com.job_portal.application_service.dto;

import lombok.Data;

@Data
public class NotificationRequest {

//    private String email;
//    private String message;
    private String email;
    private String userName;
    private String jobTitle;
    private String company;
}