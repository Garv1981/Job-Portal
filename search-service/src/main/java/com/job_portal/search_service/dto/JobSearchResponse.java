package com.job_portal.search_service.dto;

import lombok.Data;

//public class JobSearchResponse {
//}

//@Data
//public class JobSearchResponse {
//
//    private Long jobId;
//    private String title;
//    private String company;
//    private String location;
//}

//package com.job_portal.search_service.dto;

import lombok.Data;

@Data
public class JobSearchResponse {

    private Long jobId;
    private String title;
    private String company;
    private String location;
    private Double salary;
    private Integer experience;
    private String jobType;
    private String description;
}