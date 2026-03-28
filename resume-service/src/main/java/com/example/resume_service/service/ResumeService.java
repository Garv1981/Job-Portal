package com.example.resume_service.service;

//public class ResumeService {
//}

import com.example.resume_service.dto.ResumeRequest;
import com.example.resume_service.dto.ResumeResponse;
import com.example.resume_service.entity.Resume;
import com.example.resume_service.exception.ResourceNotFoundException;
import com.example.resume_service.mapper.ResumeMapper;
import com.example.resume_service.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeService {

    private final ResumeRepository repo;
    private final ResumeMapper mapper;

    // 🔥 UPLOAD RESUME
    public ResumeResponse upload(Long userId, ResumeRequest req) {

        Resume resume = new Resume();

        resume.setUserId(userId);
        resume.setFileUrl(req.getFileUrl());
        resume.setUploadedAt(LocalDateTime.now());

        repo.save(resume);

        return mapper.toResponse(resume);
    }

    // 🔥 GET BY ID
    public ResumeResponse getById(Long id) {

        Resume resume = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resume not found"));

        return mapper.toResponse(resume);
    }

    // 🔥 GET USER RESUMES
    public List<ResumeResponse> getUserResumes(Long userId) {

        return repo.findByUserId(userId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}