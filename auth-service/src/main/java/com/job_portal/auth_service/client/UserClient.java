package com.job_portal.auth_service.client;

//public interface UserClient {
//}

//package com.jobportal.auth.client;

import com.job_portal.auth_service.dto.RegisterRequest;
import com.job_portal.auth_service.dto.UserAuthResponse;
import com.job_portal.auth_service.dto.UserRequest;
import com.job_portal.auth_service.dto.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "USER-SERVICE")
public interface UserClient {

    @PostMapping("/api/users/register")
    String createUser(@RequestBody RegisterRequest request);

    @GetMapping("/api/users/auth/{email}")
    UserAuthResponse getUserByEmail(@PathVariable String email);

    @GetMapping("/api/users/profile")
    UserResponse getProfile(@RequestHeader("X-User-Email") String email);

//    @PutMapping("/api/users/me")
//    UserResponse updateProfile(@RequestBody UserRequest request);

    @GetMapping("/api/users/email/{email}")
    boolean existsByEmail(@PathVariable String email);

    @PutMapping("/api/users/reset-password")
    void resetPassword(
            @RequestParam String email,
            @RequestParam String password
    );
}
