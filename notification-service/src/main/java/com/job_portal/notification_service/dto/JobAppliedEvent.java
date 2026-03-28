package com.job_portal.notification_service.dto;

//public class JobAppliedEvent {
//}
//
//package com.job_portal.<service_name>.dto;

import lombok.Data;

@Data
public class JobAppliedEvent {

    private Long jobId;
    private Long userId;
    private String email;
    private String userName;
    private String jobTitle;
    private String company;
}