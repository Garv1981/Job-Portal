package com.example.application_service.dto;

//public class RecruiterActivityEvent {
//}

//package com.job_portal.application_service.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class RecruiterActivityEvent implements Serializable {

    private Long applicationId;
    private String status;
    private Long recruiterId;
}