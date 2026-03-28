package com.job_portal.search_service.controller;
//
////public class SearchController {
////}
//
//import com.job_portal.search_service.dto.JobSearchResponse;
//import com.job_portal.search_service.entity.JobSearch;
//import com.job_portal.search_service.repository.JobSearchRepository;
//import com.job_portal.search_service.service.SearchService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/search")
//@RequiredArgsConstructor
//public class SearchController {
//
//    private final SearchService service;
//    private final JobSearchRepository repo;
//
//    @GetMapping("/jobs")
//    public ResponseEntity<List<JobSearchResponse>> searchJobs(
//            @RequestParam String keyword,
//            @RequestParam String location
//    ) {
//
//        return ResponseEntity.ok(service.search(keyword, location));
//    }
//
////    @PostMapping("/add")
////    public String addJob(@RequestBody JobSearch job) {
////        repo.save(job);
////        return "Saved";
////    }
//
//    @PostMapping("/add")
//    public ResponseEntity<String> addJob(@RequestBody JobSearch job) {
//        repo.save(job);
//        return ResponseEntity.ok("Job indexed successfully");
//    }
//}

//package com.job_portal.search_service.controller;

import com.job_portal.search_service.dto.JobSearchResponse;
import com.job_portal.search_service.entity.JobSearch;
import com.job_portal.search_service.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RestController
//@RequestMapping("/api/search")
//@RequiredArgsConstructor
//public class SearchController {
//
//    private final SearchService service;
//
//    @GetMapping("/jobs")
//    public ResponseEntity<List<JobSearchResponse>> searchJobs(
//            @RequestParam(required = false) String keyword,
//            @RequestParam(required = false) String location
//    ) {
//        return ResponseEntity.ok(service.search(keyword, location));
//    }

//    @PostMapping("/jobs")
//    public ResponseEntity<String> addJob(@RequestBody JobSearch job) {
//        service.indexJob(job);
//        return ResponseEntity.ok("Job indexed successfully");
//    }
//}

//package com.job_portal.search_service.controller;

//import com.job_portal.search_service.dto.JobSearchResponse;
//import com.job_portal.search_service.service.SearchService;
//import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
@RequiredArgsConstructor
public class SearchController {

    private final SearchService service;

//    @GetMapping("/jobs")
//    public List<JobSearchResponse> search(
//            @RequestParam String keyword,
//            @RequestParam String location
//    ) {
//        return service.search(keyword, location);
//    }

//    @GetMapping("/jobs")
//    public List<JobSearchResponse> search(
//            @RequestParam String keyword,
//            @RequestParam String location,
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "3") int size
//    ) {
//        return service.search(keyword, location, page, size);
//    }

    @GetMapping("/jobs")
    public List<JobSearchResponse> search(
            @RequestParam String keyword,
            @RequestParam String location,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "jobId") String sortBy,
            @RequestParam(defaultValue = "desc") String order
    ) {
        return service.search(keyword, location, page, size, sortBy, order);
    }
}