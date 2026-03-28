package com.example.application_service.controller;

//public class ApplicationController {
//}

import com.example.application_service.dto.ApplicationRequest;
import com.example.application_service.dto.ApplicationResponse;
import com.example.application_service.dto.UpdateStatusRequest;
import com.example.application_service.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService service;

    // APPLY
    @PostMapping
    public ResponseEntity<ApplicationResponse> apply(
            @RequestHeader("X-User-Id") Long userId,
            @RequestHeader("X-User-Email") String email,
            @RequestBody ApplicationRequest req
    ) {
        return ResponseEntity.ok(service.apply(userId, email, req));
    }

    // JOB APPS
    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<ApplicationResponse>> getByJob(@PathVariable Long jobId) {
        return ResponseEntity.ok(service.getByJob(jobId));
    }

    // USER APPS
    @GetMapping("/candidate/{userId}")
    public ResponseEntity<List<ApplicationResponse>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getByCandidate(userId));
    }

    // UPDATE STATUS
    @PutMapping("/{id}/status")
    public ResponseEntity<ApplicationResponse> updateStatus(
            @PathVariable Long id,
            @RequestBody UpdateStatusRequest req
    ) {
        return ResponseEntity.ok(service.updateStatus(id, req.getStatus()));
    }
}