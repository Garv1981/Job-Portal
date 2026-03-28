package com.example.resume_service.dto;

import lombok.Data;

import java.time.LocalDateTime;

//public class ResumeResponse {
//}

@Data
public class ResumeResponse {

    private Long id;
    private Long userId;
    private String fileUrl;
    private LocalDateTime uploadedAt;
}