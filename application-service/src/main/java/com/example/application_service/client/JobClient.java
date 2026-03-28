package com.example.application_service.client;

import com.example.application_service.dto.ApiResponse;
import com.example.application_service.dto.JobResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//public interface JobClient {
//}

@FeignClient(name = "JOB-SERVICE")
public interface JobClient {

    @GetMapping("/api/jobs/{id}")
    ApiResponse<JobResponseDTO> getJob(@PathVariable Long id);
}