package com.job_portal.search_service.mapper;

//public class JobSearchMapper {
//}

import com.job_portal.search_service.dto.JobSearchResponse;
import com.job_portal.search_service.entity.JobSearch;
import org.springframework.stereotype.Component;

@Component
public class JobSearchMapper {

    public JobSearchResponse toResponse(JobSearch job) {

        JobSearchResponse res = new JobSearchResponse();

        res.setJobId(job.getJobId());
        res.setTitle(job.getTitle());
        res.setCompany(job.getCompany());
        res.setLocation(job.getLocation());

        return res;
    }
}
