package com.example.resume_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

//public class ResumeRequest {
//}

@Data
public class ResumeRequest {

    @NotBlank
    private String fileUrl;
}