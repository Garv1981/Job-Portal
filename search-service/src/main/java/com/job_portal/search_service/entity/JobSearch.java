package com.job_portal.search_service.entity;

//public class JobSearch {
//}

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class JobSearch {

    @Id
    private Long jobId;

    private String title;
    private String company;
    private String location;
}