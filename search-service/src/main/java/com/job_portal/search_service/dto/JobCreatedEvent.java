package com.job_portal.search_service.dto;

import lombok.Data;

//@Data
//public class JobCreatedEvent {
//
//    private Long jobId;
//    private String title;
//    private String company;
//    private String location;
////    private Long recruiterId;
//}


//package com.job_portal.job_service.dto;

//import lombok.Data;

@Data
public class JobCreatedEvent {

    private Long jobId;
    private String title;
    private String company;
    private String location;
    private Double salary;
    private Integer experience;
    private String jobType;
    private String description;
}