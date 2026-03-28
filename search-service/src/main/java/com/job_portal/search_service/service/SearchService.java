package com.job_portal.search_service.service;
//
//import com.job_portal.search_service.dto.JobSearchResponse;
//import com.job_portal.search_service.mapper.JobSearchMapper;
//import com.job_portal.search_service.repository.JobSearchRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class SearchService {
//
//    private final JobSearchRepository repo;
//    private final JobSearchMapper mapper;
//
//    public List<JobSearchResponse> search(String keyword, String location) {
//        System.out.print("search-result: "+repo
//                .findByTitleContainingIgnoreCaseAndLocationContainingIgnoreCase(
//                        keyword,
//                        location
//                )
//                .stream()
//                .map(mapper::toResponse)
//                .toList());
//        return repo
//                .findByTitleContainingIgnoreCaseAndLocationContainingIgnoreCase(
//                        keyword,
//                        location
//                )
//                .stream()
//                .map(mapper::toResponse)
//                .toList();
//    }
//}

//package com.job_portal.search_service.service;

//import com.job_portal.search_service.dto.JobCreatedEvent;
//import com.job_portal.search_service.dto.JobSearchResponse;
//import com.job_portal.search_service.entity.JobSearch;
//import com.job_portal.search_service.mapper.JobSearchMapper;
//import com.job_portal.search_service.repository.JobSearchRepository;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//@Slf4j
//public class SearchService {
//
//    private final JobSearchRepository repo;
//    private final JobSearchMapper mapper;
//
//    public List<JobSearchResponse> search(String keyword, String location) {
//
//        // Null safety (important)
//        keyword = (keyword == null) ? "" : keyword;
//        location = (location == null) ? "" : location;
//
//        log.info("Searching jobs with keyword: {} and location: {}", keyword, location);
//
//        var jobs = repo
//                .findByTitleContainingIgnoreCaseAndLocationContainingIgnoreCase(
//                        keyword,
//                        location
//                );
//
//        return jobs.stream()
//                .map(mapper::toResponse)
//                .toList();
//    }
//
//    public void indexJob(JobCreatedEvent jobCreatedEvent) {
//        JobSearch job=new JobSearch();
//        job.setJobId(jobCreatedEvent.getJobId());
//        job.setLocation(jobCreatedEvent.getLocation());
//        job.setCompany(jobCreatedEvent.getCompany());
//        job.setTitle(jobCreatedEvent.getTitle());
//        repo.save(job);
//        log.info("Job indexed successfully with id: {}", job.getJobId());
//    }
//}

//package com.job_portal.search_service.service;

import com.job_portal.search_service.dto.JobCreatedEvent;
import com.job_portal.search_service.dto.JobSearchResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final RedisTemplate<String, Object> redisTemplate;

//    public List<JobSearchResponse> search(String keyword, String location) {
//
//        List<JobSearchResponse> result = new ArrayList<>();
//
//        Set<String> keys = redisTemplate.keys("job:*");
//
//        if (keys == null) return result;
//
//        for (String key : keys) {
//
//            JobCreatedEvent job =
//                    (JobCreatedEvent) redisTemplate.opsForValue().get(key);
//
//            if (job == null) continue;
//
//            if (job.getTitle().toLowerCase().contains(keyword.toLowerCase()) &&
//                    job.getLocation().toLowerCase().contains(location.toLowerCase())) {
//
//                JobSearchResponse res = new JobSearchResponse();
//
//                res.setJobId(job.getJobId());
//                res.setTitle(job.getTitle());
//                res.setCompany(job.getCompany());
//                res.setLocation(job.getLocation());
//                res.setSalary(job.getSalary());
//                res.setExperience(job.getExperience());
//                res.setJobType(job.getJobType());
//                res.setDescription(job.getDescription());
//
//                result.add(res);
//            }
//        }
//
//        return result;
//    }

//    public List<JobSearchResponse> search(String keyword, String location) {
//
//        String titleKey = "index:title:" + keyword.toLowerCase();
//        String locationKey = "index:location:" + location.toLowerCase();
//
//        // 🔥 INTERSECTION (VERY POWERFUL)
//        Set<Object> jobKeys =
//                redisTemplate.opsForSet().intersect(titleKey, locationKey);

//        List<JobSearchResponse> result = new ArrayList<>();
//
//        if (jobKeys == null) return result;
//
//        for (Object key : jobKeys) {
//
//            JobCreatedEvent job =
//                    (JobCreatedEvent) redisTemplate.opsForHash().get("jobs", key);


//    public List<JobSearchResponse> search(String keyword, String location, int page, int size) {
//
//        Set<Object> jobKeys =
//                redisTemplate.opsForSet().intersect(
//                        "index:title:" + keyword.toLowerCase(),
//                        "index:location:" + location.toLowerCase()
//                );
//
//        List<Object> keyList = new ArrayList<>(jobKeys);
//
//        int start = page * size;
//        int end = Math.min(start + size, keyList.size());
//
//        List<JobSearchResponse> result = new ArrayList<>();
//
//        for (int i = start; i < end; i++) {
//
//            JobCreatedEvent job =
//                    (JobCreatedEvent) redisTemplate.opsForHash().get("jobs", keyList.get(i));
//
//            if (job == null) continue;
//
//            JobSearchResponse res = new JobSearchResponse();
//
//            res.setJobId(job.getJobId());
//            res.setTitle(job.getTitle());
//            res.setCompany(job.getCompany());
//            res.setLocation(job.getLocation());
//            res.setSalary(job.getSalary());
//            res.setExperience(job.getExperience());
//            res.setJobType(job.getJobType());
//            res.setDescription(job.getDescription());
//
//            result.add(res);
//        }
//
//        return result;
//    }

//    public List<JobSearchResponse> search(
//            String keyword,
//            String location,
//            int page,
//            int size,
//            String sortBy,
//            String order
//    ) {
//
////        Set<Object> jobKeys =
////                redisTemplate.opsForSet().intersect(
////                        "index:title:" + keyword.toLowerCase(),
////                        "index:location:" + location.toLowerCase()
////                );
//
//        Set<Object> jobKeys = new HashSet<>();
//
//        Set<Object> titleSet =
//                redisTemplate.opsForSet().members("index:title:" + keyword.toLowerCase());
//
//        Set<Object> locationSet =
//                redisTemplate.opsForSet().members("index:location:" + location.toLowerCase());
//
//        if (titleSet != null) jobKeys.addAll(titleSet);
//        if (locationSet != null) jobKeys.addAll(locationSet);
//
//        if (jobKeys == null) return new ArrayList<>();
//
//        List<JobSearchResponse> allJobs = new ArrayList<>();
//
//        for (Object key : jobKeys) {
//
//            JobCreatedEvent job =
//                    (JobCreatedEvent) redisTemplate.opsForHash().get("jobs", key);
//
//            if (job == null) continue;
//
////            JobSearchResponse res = map(job);
////            allJobs.add(res);
////            if (job == null) continue;
////
//            JobSearchResponse res = new JobSearchResponse();
//
//            res.setJobId(job.getJobId());
//            res.setTitle(job.getTitle());
//            res.setCompany(job.getCompany());
//            res.setLocation(job.getLocation());
//            res.setSalary(job.getSalary());
//            res.setExperience(job.getExperience());
//            res.setJobType(job.getJobType());
//            res.setDescription(job.getDescription());
//
//            allJobs.add(res);
//        }
//
//        // 🔥 SORTING LOGIC
//        Comparator<JobSearchResponse> comparator;
//
//        switch (sortBy.toLowerCase()) {
//
//            case "salary":
//                comparator = Comparator.comparing(JobSearchResponse::getSalary);
//                break;
//
//            case "experience":
//                comparator = Comparator.comparing(JobSearchResponse::getExperience);
//                break;
//
//            default:
//                comparator = Comparator.comparing(JobSearchResponse::getJobId); // latest
//        }
//
//        // 🔥 ORDER
//        if ("desc".equalsIgnoreCase(order)) {
//            comparator = comparator.reversed();
//        }
//
//        allJobs.sort(comparator);
//
//        // 🔥 PAGINATION
//        int start = page * size;
//        int end = Math.min(start + size, allJobs.size());
//
//        if (start > end) return new ArrayList<>();
//
//        return allJobs.subList(start, end);
//    }

public List<JobSearchResponse> search(
        String keyword,
        String location,
        int page,
        int size,
        String sortBy,
        String order
) {

    // 🔥 1. COLLECT MATCHES (LOOSE SEARCH - OR)
    Set<Object> jobKeys = new HashSet<>();

    if (keyword != null && !keyword.isBlank()) {
        Set<Object> titleSet =
                redisTemplate.opsForSet().members("index:title:" + keyword.toLowerCase());

        if (titleSet != null) jobKeys.addAll(titleSet);
    }

    if (location != null && !location.isBlank()) {
        Set<Object> locationSet =
                redisTemplate.opsForSet().members("index:location:" + location.toLowerCase());

        if (locationSet != null) jobKeys.addAll(locationSet);
    }

    if (jobKeys.isEmpty()) return new ArrayList<>();


    // 🔥 2. SCORING (RANKING)
    Map<JobSearchResponse, Integer> scoredJobs = new HashMap<>();

    for (Object key : jobKeys) {

        JobCreatedEvent job =
                (JobCreatedEvent) redisTemplate.opsForHash().get("jobs", key);

        if (job == null) continue;

        JobSearchResponse res = new JobSearchResponse();

        res.setJobId(job.getJobId());
        res.setTitle(job.getTitle());
        res.setCompany(job.getCompany());
        res.setLocation(job.getLocation());
        res.setSalary(job.getSalary());
        res.setExperience(job.getExperience());
        res.setJobType(job.getJobType());
        res.setDescription(job.getDescription());

        // 🔥 CALCULATE SCORE
        int score = 0;

        if (keyword != null &&
                job.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
            score += 2; // keyword match weight
        }

        if (location != null &&
                job.getLocation().equalsIgnoreCase(location)) {
            score += 1; // location match weight
        }

        scoredJobs.put(res, score);
    }


    // 🔥 3. SORT BY RANKING (HIGH SCORE FIRST)
    List<JobSearchResponse> allJobs = scoredJobs.entrySet()
            .stream()
            .sorted((a, b) -> b.getValue() - a.getValue()) // ⭐ ranking
            .map(Map.Entry::getKey)
            .toList();


    // 🔥 4. SECONDARY SORT (OPTIONAL)
    Comparator<JobSearchResponse> comparator;

    switch (sortBy.toLowerCase()) {

        case "salary":
            comparator = Comparator.comparing(JobSearchResponse::getSalary);
            break;

        case "experience":
            comparator = Comparator.comparing(JobSearchResponse::getExperience);
            break;

        default:
            comparator = Comparator.comparing(JobSearchResponse::getJobId); // latest
    }

    if ("desc".equalsIgnoreCase(order)) {
        comparator = comparator.reversed();
    }

    allJobs = allJobs.stream()
            .sorted(comparator)
            .toList();


    // 🔥 5. PAGINATION
    int start = page * size;
    int end = Math.min(start + size, allJobs.size());

    if (start >= allJobs.size()) return new ArrayList<>();

    return allJobs.subList(start, end);
}

}