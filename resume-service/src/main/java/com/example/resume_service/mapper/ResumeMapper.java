package com.example.resume_service.mapper;

//public class ResumeMapper {
//}

import com.example.resume_service.dto.ResumeResponse;
import com.example.resume_service.entity.Resume;
import org.springframework.stereotype.Component;

@Component
public class ResumeMapper {

    public ResumeResponse toResponse(Resume resume) {

        ResumeResponse res = new ResumeResponse();

        res.setId(resume.getId());
        res.setUserId(resume.getUserId());
        res.setFileUrl(resume.getFileUrl());
        res.setUploadedAt(resume.getUploadedAt());

        return res;
    }
}