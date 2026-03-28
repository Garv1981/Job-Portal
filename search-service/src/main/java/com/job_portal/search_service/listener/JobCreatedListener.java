package com.job_portal.search_service.listener;

//public class JobCreatedListener {
//}

//import com.job_portal.search_service.dto.JobCreatedEvent;
//import com.job_portal.search_service.service.SearchService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Component;
//
//@Component
//@RequiredArgsConstructor
//public class JobCreatedListener {
//
//    private final SearchService service;
//
//    @KafkaListener(topics = "job.created", groupId = "search-group")
//    public void consume(JobCreatedEvent event) {
//
//        System.out.println("Search received: " + event);
//
//        service.indexJob(event);
//    }
//}

//package com.job_portal.search_service.listener;

import com.job_portal.search_service.dto.JobCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JobCreatedListener {

    private final RedisTemplate<String, Object> redisTemplate;

//    @KafkaListener(topics = "job.created", groupId = "search-group")
//    public void consume(JobCreatedEvent event) {
//
//        System.out.println("Saving job in Redis: " + event);


@KafkaListener(topics = "job.created", groupId = "search-group")
public void consume(JobCreatedEvent event) {

    String jobKey = "job:" + event.getJobId();

    // 1️⃣ Store full job
    redisTemplate.opsForHash().put("jobs", jobKey, event);

    // 🔥 FIX: TOKENIZE TITLE
    String[] words = event.getTitle().toLowerCase().split(" ");

    for (String word : words) {
        redisTemplate.opsForSet().add("index:title:" + word, jobKey);
    }

    // 3️⃣ Location index
    redisTemplate.opsForSet().add(
            "index:location:" + event.getLocation().toLowerCase(),
            jobKey
    );

    System.out.println("Indexed job properly: " + event);
}

}

