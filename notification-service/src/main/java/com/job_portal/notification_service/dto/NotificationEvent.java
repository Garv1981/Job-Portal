package com.job_portal.notification_service.dto;

import lombok.Data;

//public class NotificationEvent {
//}

@Data
public class NotificationEvent {

    private String event;
    private Long jobId;
    private Long candidateId;
}