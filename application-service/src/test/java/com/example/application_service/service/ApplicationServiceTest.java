package com.example.application_service.service;

import com.example.application_service.client.JobClient;
import com.example.application_service.client.UserClient;
import com.example.application_service.config.KafkaProducerService;
import com.example.application_service.dto.*;
import com.example.application_service.entity.Application;
import com.example.application_service.mapper.ApplicationMapper;
import com.example.application_service.repository.ApplicationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ApplicationServiceTest {

    // 1. MOCK THE MULTIPLE DEPENDENCIES
    @Mock
    private ApplicationRepository repo;

    @Mock
    private KafkaProducerService kafkaProducerService;

    @Mock
    private JobClient jobClient;

    @Mock
    private UserClient userClient;

    @Mock
    private ApplicationMapper mapper;

    // 2. INJECT INTO REAL SERVICE
    @InjectMocks
    private ApplicationService applicationService;

    @Test
    void testApply_Success() {
        // ARRANGE: Fake Application Request
        ApplicationRequest req = new ApplicationRequest();
        req.setJobId(10L);
        req.setResumeId("50");

        // Fake Job response from JobClient
        JobResponseDTO fakeJob = new JobResponseDTO();
        fakeJob.setTitle("Backend Engineer");
        fakeJob.setCompanyName("OpenAI");
        ApiResponse<JobResponseDTO> apiResponse = new ApiResponse<>();
        apiResponse.setData(fakeJob);

        // Fake User response from UserClient
        UserResponse fakeUser = new UserResponse();
        fakeUser.setEmail("applicant@test.com");
        fakeUser.setName(" Garv");

        // Tell standard DB we haven't applied yet
        when(repo.existsByJobIdAndCandidateId(10L, 99L)).thenReturn(false);
        when(jobClient.getJob(10L)).thenReturn(apiResponse);
        when(userClient.getProfile("applicant@test.com")).thenReturn(fakeUser);
        
        // Mock the mapper so it doesn't return null
        when(mapper.mapToResponse(any(Application.class))).thenReturn(new ApplicationResponse());

        // ACT
        ApplicationResponse response = applicationService.apply(99L, "applicant@test.com", req);

        // ASSERT: Check that we successfully passed all logic, saved DB, and fired Kafka event
        assertNotNull(response);
        verify(repo, times(1)).save(any(Application.class));
        verify(kafkaProducerService, times(1)).sendJobAppliedEvent(any(JobAppliedEvent.class));
    }

    @Test
    void testApply_AlreadyApplied_ThrowsException() {
        // ARRANGE
        ApplicationRequest req = new ApplicationRequest();
        req.setJobId(10L);
        
        ApiResponse<JobResponseDTO> apiResponse = new ApiResponse<>();
        when(jobClient.getJob(10L)).thenReturn(apiResponse);
        
        // Tell DB we ALREADY applied
        when(repo.existsByJobIdAndCandidateId(10L, 99L)).thenReturn(true);

        // ACT & ASSERT
        Exception exception = assertThrows(RuntimeException.class, () -> {
            applicationService.apply(99L, "applicant@test.com", req);
        });

        assertEquals("Already applied", exception.getMessage());
        verify(repo, never()).save(any(Application.class)); // Ensure fake DB does not save duplicate!
    }
}
