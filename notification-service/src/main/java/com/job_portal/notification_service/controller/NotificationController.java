package com.job_portal.notification_service.controller;

import com.job_portal.notification_service.dto.NotificationRequest;
import com.job_portal.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService service;

    @PostMapping
    public ResponseEntity<String> send(@RequestBody NotificationRequest req) {

        return ResponseEntity.ok(service.send(req));
    }
}