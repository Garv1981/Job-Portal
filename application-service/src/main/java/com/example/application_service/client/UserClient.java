package com.example.application_service.client;

//public interface UserClient {
//}

import com.example.application_service.dto.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "USER-SERVICE")
public interface UserClient {

    @GetMapping("/api/users/email/{email}") // or better create ID API later
    boolean existsByEmail(@PathVariable String email);

    @GetMapping("/api/users/profile")
    UserResponse getProfile(@RequestHeader("X-User-Email") String email);
}