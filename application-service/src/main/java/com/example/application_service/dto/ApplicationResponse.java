package com.example.application_service.dto;

//public class ApplicationResponse {
//}

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApplicationResponse {

    private Long id;
    private Long jobId;
    private Long candidateId;
    private String resumeId;
    private String status;
    private LocalDateTime appliedAt;
}