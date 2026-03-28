package com.example.application_service.service;

//public class ApplicationService {
//}
//
//import com.example.application_service.client.AnalyticsClient;
//import com.example.application_service.client.JobClient;
//import com.example.application_service.client.NotificationClient;
//import com.example.application_service.client.UserClient;
//import com.example.application_service.dto.*;
//import com.example.application_service.entity.Application;
//import com.example.application_service.entity.ApplicationStatus;
//import com.example.application_service.exception.ResourceNotFoundException;
//import com.example.application_service.mapper.ApplicationMapper;
//import com.example.application_service.repository.ApplicationRepository;
//import lombok.RequiredArgsConstructor;
////import org.springframework.amqp.rabbit.core.RabbitTemplate;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class ApplicationService {
//
//    private final ApplicationRepository repo;
//    private final ApplicationMapper mapper;
//    private final JobClient jobClient;
//    private final NotificationClient notificationClient;
//    private final UserClient userClient; // already exists
//    private final AnalyticsClient analyticsClient;
//
////    @Autowired
////    private RabbitTemplate rabbitTemplate;
//
//    @Autowired
//    private KafkaTemplate<String, JobAppliedEvent> kafkaTemplate;
//
////public ApplicationResponse apply(Long userId, String email, ApplicationRequest req) {
////
////    // 1️⃣ Validate + fetch job
////    JobResponseDTO job;
////    ApiResponse<JobResponseDTO> response;
////
////    try {
////        response = jobClient.getJob(req.getJobId());
////        job = response.getData();   // ✅ important
////        System.out.println("job: " + job);
////    } catch (Exception e) {
////        throw new ResourceNotFoundException("Job not found");
////    }
////
////        System.out.println("job: "+job);
////    // 2️⃣ Prevent duplicate
////    if (repo.existsByJobIdAndCandidateId(req.getJobId(), userId)) {
////        throw new RuntimeException("Already applied");
////    }
////
////    // 3️⃣ Save
////    Application app = new Application();
////
////    app.setJobId(req.getJobId());
////    app.setCandidateId(userId);
////    app.setResumeId(req.getResumeId());
////    app.setStatus(ApplicationStatus.APPLIED);
////    app.setAppliedAt(LocalDateTime.now());
////
////    repo.save(app);
////
////    // 🔥 CALL ANALYTICS
//////    analyticsClient.jobApplied();
////
////
////
////    // 4️⃣ Get user
////    UserResponse user = userClient.getProfile(email);
////
////
////    JobAppliedEvent event = new JobAppliedEvent();
////
////    event.setJobId(req.getJobId());
////    event.setUserId(userId);
////    event.setEmail(user.getEmail());
////    event.setUserName(user.getName());
////    event.setJobTitle(job.getTitle());
////    event.setCompany(job.getCompanyName());
////
//////    rabbitTemplate.convertAndSend(
//////            "job.exchange",
//////            "job.applied",
//////            event
//////    );
////
////    kafkaTemplate.send("job.applied", event);
////
////
////    // 5️⃣ Send professional notification
////    NotificationRequest notification = new NotificationRequest();
////
////    notification.setEmail(user.getEmail());
////    notification.setUserName(user.getName());
////    notification.setJobTitle(job.getTitle());         // ✅ FIXED
////    notification.setCompany(job.getCompanyName());    // ✅ BETTER
////
////    notificationClient.sendNotification(notification);
////
////    return mapper.mapToResponse(app);
////}
//
//
//
//
////public ApplicationResponse apply(Long userId, String email, ApplicationRequest req) {
////
////    // 1️⃣ Validate + fetch job
////    JobResponseDTO job;
////    ApiResponse<JobResponseDTO> response;
////
////    try {
////        response = jobClient.getJob(req.getJobId());
////        job = response.getData();
////        System.out.println("job: " + job);
////    } catch (Exception e) {
////        throw new ResourceNotFoundException("Job not found");
////    }
////
////    // 2️⃣ Prevent duplicate
////    if (repo.existsByJobIdAndCandidateId(req.getJobId(), userId)) {
////        throw new RuntimeException("Already applied");
////    }
////
////    // 3️⃣ Save application
////    Application app = new Application();
////
////    app.setJobId(req.getJobId());
////    app.setCandidateId(userId);
////    app.setResumeId(req.getResumeId());
////    app.setStatus(ApplicationStatus.APPLIED);
////    app.setAppliedAt(LocalDateTime.now());
////
////    repo.save(app);
////
////    // 4️⃣ Get user
////    UserResponse user = userClient.getProfile(email);
////
////    // 5️⃣ 🔥 PUBLISH EVENT (MAIN CHANGE)
////    JobAppliedEvent event = new JobAppliedEvent();
////
////    event.setJobId(req.getJobId());
////    event.setUserId(userId);
////    event.setEmail(user.getEmail());
////    event.setUserName(user.getName());
////    event.setJobTitle(job.getTitle());
////    event.setCompany(job.getCompanyName());
////
//////    rabbitTemplate.convertAndSend(
//////            "job.exchange",
//////            "job.applied",
//////            event
//////    );
////
////    kafkaTemplate.send("job.applied", event);
////
////    // ✅ NO direct calls to notification/analytics
////
////    return mapper.mapToResponse(app);
////}
//
//
//public ApplicationResponse apply(Long userId, String email, ApplicationRequest req) {
//
//    // 1️⃣ Fetch job
//    JobResponseDTO job;
//    try {
//        ApiResponse<JobResponseDTO> response = jobClient.getJob(req.getJobId());
//        job = response.getData();
//    } catch (Exception e) {
//        throw new ResourceNotFoundException("Job not found");
//    }
//
//    // 2️⃣ Prevent duplicate
//    if (repo.existsByJobIdAndCandidateId(req.getJobId(), userId)) {
//        throw new RuntimeException("Already applied");
//    }
//
//    // 3️⃣ Save application
//    Application app = new Application();
//    app.setJobId(req.getJobId());
//    app.setCandidateId(userId);
//    app.setResumeId(req.getResumeId());
//    app.setStatus(ApplicationStatus.APPLIED);
//    app.setAppliedAt(LocalDateTime.now());
//
//    repo.save(app);
//
//    // 4️⃣ Get user
//    UserResponse user = userClient.getProfile(email);
//
//    // 5️⃣ Build Event
//    JobAppliedEvent event = buildEvent(req, userId, user, job);
//
//    // 6️⃣ Publish Event (Kafka)
//    kafkaProducerService.publishJobAppliedEvent(event);
//
//    return mapper.mapToResponse(app);
//}
//
//
//
//    // 🔥 GET BY JOB
//    public List<ApplicationResponse> getByJob(Long jobId) {
//        return repo.findByJobId(jobId)
//                .stream()
//                .map(mapper::mapToResponse)
//                .toList();
//    }
//
//    // 🔥 GET BY USER
//    public List<ApplicationResponse> getByCandidate(Long userId) {
//        return repo.findByCandidateId(userId)
//                .stream()
//                .map(mapper::mapToResponse)
//                .toList();
//    }
//
//    // 🔥 UPDATE STATUS
//    public ApplicationResponse updateStatus(Long id, String status) {
//
//        Application app = repo.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
//
//        app.setStatus(ApplicationStatus.valueOf(status));
//
//        repo.save(app);
////        analyticsClient.recruiterActivity();
//
////        rabbitTemplate.convertAndSend(
////                "job.exchange",
////                "recruiter.activity",
////                "recruiter_action"
////        );
//
////        kafkaTemplate.send("job.applied", event);
//
//
//        return mapper.mapToResponse(app);
//    }
//
//
//    private JobAppliedEvent buildEvent(ApplicationRequest req, Long userId,
//                                       UserResponse user, JobResponseDTO job) {
//
//        JobAppliedEvent event = new JobAppliedEvent();
//
//        event.setJobId(req.getJobId());
//        event.setUserId(userId);
//        event.setEmail(user.getEmail());
//        event.setUserName(user.getName());
//        event.setJobTitle(job.getTitle());
//        event.setCompany(job.getCompanyName());
//
//        return event;
//    }
//}


//package com.job_portal.application_service.service;
import com.example.application_service.exception.ResourceNotFoundException;

import com.example.application_service.client.JobClient;
import com.example.application_service.client.UserClient;
import com.example.application_service.dto.*;
import com.example.application_service.entity.Application;
import com.example.application_service.entity.ApplicationStatus;
import com.example.application_service.config.KafkaProducerService;
import com.example.application_service.mapper.ApplicationMapper;
import com.example.application_service.entity.*;
import com.example.application_service.repository.ApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository repo;
    private final KafkaProducerService kafkaProducerService;
    private final JobClient jobClient;
    private final UserClient userClient;
    private final ApplicationMapper mapper;

    public ApplicationResponse apply(Long userId, String email, ApplicationRequest req) {
        System.out.println("hello"+req);
        // 1️⃣ Fetch Job
        JobResponseDTO job;
        try {
            ApiResponse<JobResponseDTO> response = jobClient.getJob(req.getJobId());
            job = response.getData();
        } catch (Exception e) {
            throw new ResourceNotFoundException("Job not found");
        }

        // 2️⃣ Prevent duplicate
        if (repo.existsByJobIdAndCandidateId(req.getJobId(), userId)) {
            throw new RuntimeException("Already applied");
        }

        // 3️⃣ Save application
        Application app = new Application();
        app.setJobId(req.getJobId());
        app.setCandidateId(userId);
        app.setResumeId(req.getResumeId());
        app.setStatus(ApplicationStatus.APPLIED);
        app.setAppliedAt(LocalDateTime.now());

        repo.save(app);

        // 4️⃣ Fetch User
        UserResponse user = userClient.getProfile(email);

        // 5️⃣ Build Event
        JobAppliedEvent event = new JobAppliedEvent();
        event.setJobId(req.getJobId());
        event.setUserId(userId);
        event.setEmail(user.getEmail());
        event.setUserName(user.getName());
        event.setJobTitle(job.getTitle());
        event.setCompany(job.getCompanyName());

        // 6️⃣ Send Event to Kafka
        kafkaProducerService.sendJobAppliedEvent(event);

        return mapper.mapToResponse(app);
    }

    public List<ApplicationResponse> getByJob(Long jobId) {
        return repo.findByJobId(jobId)
                .stream()
                .map(mapper::mapToResponse)
                .toList();
    }

    public List<ApplicationResponse> getByCandidate(Long userId) {
        return repo.findByCandidateId(userId)
                .stream()
                .map(mapper::mapToResponse)
                .toList();
    }

//    public ApplicationResponse updateStatus(Long id, String status) {
//
//        Application app = repo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Application not found"));
//
//        app.setStatus(ApplicationStatus.valueOf(status));
//        repo.save(app);
//
//        return mapper.mapToResponse(app);
//    }

    public ApplicationResponse updateStatus(Long id, String status) {

        // 1️⃣ Fetch application
        Application app = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        // 2️⃣ Update status
        app.setStatus(ApplicationStatus.valueOf(status));
        repo.save(app);

        // 3️⃣ Build Event
        RecruiterActivityEvent event = new RecruiterActivityEvent();

        event.setApplicationId(app.getId());
        event.setStatus(status);
        event.setRecruiterId(app.getCandidateId()); // adjust if recruiterId exists

        // 4️⃣ Send to Kafka
        kafkaProducerService.sendRecruiterActivityEvent(event);

        return mapper.mapToResponse(app);
    }
}