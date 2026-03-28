package com.example.application_service.dto;

//public class UpdateStatusRequest {
//}

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateStatusRequest {
    private String status;
}