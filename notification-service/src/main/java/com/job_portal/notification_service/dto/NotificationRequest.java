package com.job_portal.notification_service.dto;

import lombok.Data;

@Data
public class NotificationRequest {


    private String email;
    private String userName;
    private String jobTitle;
    private String company;
}