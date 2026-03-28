package com.example.application_service.config;

//public class KafkaProducerService {
//}

//import com.example.application_service.dto.JobAppliedEvent;
//import lombok.RequiredArgsConstructor;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class KafkaProducerService {
//
//    private final KafkaTemplate<String, Object> kafkaTemplate;
//
//    public void publishJobAppliedEvent(JobAppliedEvent event) {
//        kafkaTemplate.send("job.applied", String.valueOf(event.getUserId()), event);
//
//        System.out.println("✅ Event sent to Kafka: " + event);
//    }
//}

//package com.job_portal.application_service.kafka;

import com.example.application_service.dto.JobAppliedEvent;
import com.example.application_service.dto.RecruiterActivityEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC = "job.applied";
    private static final String RECRUITER_ACTIVITY_TOPIC = "recruiter.activity";

    public void sendJobAppliedEvent(JobAppliedEvent event) {
        kafkaTemplate.send(TOPIC, String.valueOf(event.getUserId()), event);
        System.out.println("✅ Sent event to Kafka: " + event);
    }

    public void sendRecruiterActivityEvent(RecruiterActivityEvent event) {
        kafkaTemplate.send(RECRUITER_ACTIVITY_TOPIC,
                String.valueOf(event.getApplicationId()),
                event);
        System.out.println("🔥 Recruiter activity event sent: " + event);
    }
}