package com.job_portal.search_service.repository;

//public class JobSearchRepository {
//}

import com.job_portal.search_service.entity.JobSearch;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;


public interface JobSearchRepository extends JpaRepository<JobSearch, Long> {

    List<JobSearch> findByTitleContainingIgnoreCaseAndLocationContainingIgnoreCase(
            String title,
            String location
    );
}