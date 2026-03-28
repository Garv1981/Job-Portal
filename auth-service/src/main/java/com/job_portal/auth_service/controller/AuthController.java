package com.job_portal.auth_service.controller;


import com.job_portal.auth_service.dto.*;
import com.job_portal.auth_service.service.AuthService;
//import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
//import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest req) {
        System.out.println("register check");
        return service.register(req);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest req) {
//        System.out.println("auth-controller-login");
        return service.login(req);
    }

    @GetMapping("/profile")
    public UserResponse getProfile(
            @RequestHeader("X-User-Email") String email
    ) {
        System.out.println("email-auth: "+email);
        return service.getProfile(email);
    }

//    @PutMapping("/me")
//    public UserResponse updateProfile(HttpServletRequest req, @RequestBody UserRequest request) {
//        System.out.println("profile-update");
//        String email = req.getHeader("X-User-Email");
//        System.out.println("Auth received email: " + email);
//        return service.updateProfile(request);
//    }

    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestBody ForgotPasswordRequest req) {
        return service.forgotPassword(req.getEmail());
    }

    @PostMapping("/verify-otp")
    public ResetTokenResponse verifyOtp(@RequestBody VerifyOtpRequest req) {
        return service.verifyOtp(req.getEmail(), req.getOtp());
    }

    @PostMapping("/reset-password")
    public String resetPassword(@RequestBody ResetPasswordRequest req) {
        return service.resetPassword(req);
    }


//    @GetMapping("/test")
//    public String test() {
//        return "Auth working";
//    }


    @GetMapping("/test")
    public String test() {
        System.out.println("TEST API HIT");  // ❌ avoid this
        log.info("Test API called");         // ✅ use this
        return "ok";
    }

}