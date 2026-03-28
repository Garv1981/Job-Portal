package com.example.resume_service.controller;

//public class ResumeController {
//}

import com.example.resume_service.dto.ResumeRequest;
import com.example.resume_service.dto.ResumeResponse;
import com.example.resume_service.service.ResumeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService service;

    // 🔥 UPLOAD
    @PostMapping
    public ResponseEntity<ResumeResponse> upload(
            @RequestHeader("X-User-Id") Long userId,
            @Valid @RequestBody ResumeRequest req
    ) {
        System.out.println("req: "+req);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.upload(userId, req));
    }

    // 🔥 GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ResumeResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // 🔥 GET MY RESUMES
    @GetMapping("/me")
    public ResponseEntity<List<ResumeResponse>> getMyResumes(@RequestHeader("X-User-Id") Long userId) {

        return ResponseEntity.ok(service.getUserResumes(userId));
    }
}