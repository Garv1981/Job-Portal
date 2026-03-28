package com.example.resume_service.service;

import com.example.resume_service.dto.ResumeRequest;
import com.example.resume_service.dto.ResumeResponse;
import com.example.resume_service.entity.Resume;
import com.example.resume_service.exception.ResourceNotFoundException;
import com.example.resume_service.mapper.ResumeMapper;
import com.example.resume_service.repository.ResumeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ResumeServiceTest {

    @Mock
    private ResumeRepository repo;

    @Mock
    private ResumeMapper mapper;

    @InjectMocks
    private ResumeService resumeService;

    @Test
    void testUploadResume_Success() {
        // ARRANGE
        ResumeRequest req = new ResumeRequest();
        req.setFileUrl("https://s3.aws.com/my-resume.pdf");

        ResumeResponse fakeResponse = new ResumeResponse();
        fakeResponse.setFileUrl("https://s3.aws.com/my-resume.pdf");

        when(mapper.toResponse(any(Resume.class))).thenReturn(fakeResponse);

        // ACT
        ResumeResponse response = resumeService.upload(100L, req);

        // ASSERT
        assertNotNull(response);
        assertEquals("https://s3.aws.com/my-resume.pdf", response.getFileUrl());
        verify(repo, times(1)).save(any(Resume.class)); // Verifying we hit the database
    }

    @Test
    void testGetResumeById_NotFound() {
        // ARRANGE
        when(repo.findById(55L)).thenReturn(Optional.empty());

        // ACT & ASSERT
        Exception exception = assertThrows(ResourceNotFoundException.class, () -> {
            resumeService.getById(55L);
        });

        assertEquals("Resume not found", exception.getMessage());
    }
}
