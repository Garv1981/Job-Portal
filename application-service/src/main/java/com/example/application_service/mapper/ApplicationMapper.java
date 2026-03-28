package com.example.application_service.mapper;

//public class ApplicationMapper {
//}

import com.example.application_service.dto.ApplicationResponse;
import com.example.application_service.entity.Application;
import org.springframework.stereotype.Component;

@Component
public class ApplicationMapper {

    public ApplicationResponse mapToResponse(Application app) {

        ApplicationResponse res = new ApplicationResponse();

        res.setId(app.getId());
        res.setJobId(app.getJobId());
        res.setCandidateId(app.getCandidateId());
        res.setResumeId(app.getResumeId());
        res.setStatus(app.getStatus().name());
        res.setAppliedAt(app.getAppliedAt());

        return res;
    }
}