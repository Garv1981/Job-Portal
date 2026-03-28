package com.example.application_service.client;

//public class NotificationClient {
//}

//package com.job_portal.application_service.client;

import com.example.application_service.dto.NotificationRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "NOTIFICATION-SERVICE")
public interface NotificationClient {

    @PostMapping("/api/notifications")
    String sendNotification(@RequestBody NotificationRequest request);
}