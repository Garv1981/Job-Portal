package com.example.application_service.dto;

//public class JobResponse {
//}
//
//package com.job_portal.application_service.dto;

import lombok.Data;

@Data
public class JobResponseDTO {

    private Long id;
    private String title;
    private String companyName;
}