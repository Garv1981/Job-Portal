package com.job_portal.user_service.controller;



import com.job_portal.user_service.dto.*;
import com.job_portal.user_service.entity.User;
import com.job_portal.user_service.exception.AccessDeniedException;
import com.job_portal.user_service.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // ✅ REGISTER
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest req) {
        System.out.println("user-register");
        return service.register(req);
    }

    // ✅ USED BY AUTH SERVICE
    @GetMapping("/auth/{email}")
    public UserAuthResponse getUser(@PathVariable String email) {
        return service.getUserForAuth(email);
    }

    @GetMapping("/me")
    public String getUser(@RequestHeader("X-User-Email") String email,@RequestHeader("X-User-Role") String role) {
        if (!role.equals("JOB_SEEKER")) {
            throw new AccessDeniedException("Access Denied");
        }
        return email;
    }

    @GetMapping("/profile")
    public UserResponse getProfile(
            @RequestHeader("X-User-Email") String email
    ) {
        return service.getUserProfile(email);
    }

    @PutMapping("/me")
    public UserResponse updateProfile(
            HttpServletRequest request,
            @RequestBody UserRequest req
    ) {
        String email = request.getHeader("X-User-Email");
        System.out.println("user-profile-page"+email);
        return service.updateUserProfile(email, req);
    }

    @GetMapping("/email/{email}")
    public boolean existsByEmail(@PathVariable String email) {
        return service.existsByEmail(email);
    }

    @PutMapping("/reset-password")
    public void resetPassword(
            @RequestParam String email,
            @RequestParam String password
    ) {
        service.resetPassword(email, password);
    }
}