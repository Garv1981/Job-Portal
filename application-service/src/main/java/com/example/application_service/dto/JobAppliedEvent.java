package com.example.application_service.dto;

//public class JobAppliedEvent {
//}
//
//package com.job_portal.application_service.dto;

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