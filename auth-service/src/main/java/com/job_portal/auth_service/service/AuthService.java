package com.job_portal.auth_service.service;

//public class AuthService {
//}

//package com.jobportal.auth.service;

import com.job_portal.auth_service.client.UserClient;
import com.job_portal.auth_service.dto.*;
//import com.job_portal.auth_service.entity.AuthUser;
import com.job_portal.auth_service.exception.EmailNotVerifiedException;
import com.job_portal.auth_service.exception.InvalidCredentialsException;
import com.job_portal.auth_service.exception.UserAlreadyExistsException;
import com.job_portal.auth_service.exception.UserNotFoundException;
//import com.job_portal.auth_service.repository.AuthRepository;
import com.job_portal.auth_service.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.server.ResponseStatusException;


@Service
public class AuthService {

    private final UserClient userClient;
    private final BCryptPasswordEncoder encoder;
    private final JwtService jwtService;

//    private final UserRepository userRepository;
//    @Autowired
    private final OtpService otpService;
    private final ResetTokenService resetTokenService;
    private final EmailService emailService;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthService(UserClient userClient,
                       BCryptPasswordEncoder encoder,
                       JwtService jwtService, OtpService otpService, ResetTokenService resetTokenService, EmailService emailService, BCryptPasswordEncoder passwordEncoder) {
        this.userClient = userClient;
        this.encoder = encoder;
        this.jwtService = jwtService;
        this.otpService = otpService;
        this.resetTokenService = resetTokenService;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }

    public String register(RegisterRequest req) {

        // call user-service
        System.out.println("service-register"+req);
        try {
            userClient.createUser(req);
        } catch (Exception e) {
            e.printStackTrace();  // 🔥 VERY IMPORTANT
            throw e;
        }
//        userClient.createUser(req);
        System.out.println("after-service");
        return "User Registered Successfully";
    }

    public String login(LoginRequest req) {

        UserAuthResponse user = userClient.getUserByEmail(req.getEmail());
        System.out.println("user from user-service: "+user);
        if (user == null) {
            throw new RuntimeException("Invalid credentials");
        }

//        if (!user.isEmailVerified()) {
//            throw new RuntimeException("Email not verified");
//        }
//        if (!user.isEmailVerified()) {
//            throw new EmailNotVerifiedException("Please verify your email first");
//        }

        if (!encoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        System.out.println("near to token");
        return jwtService.generateToken(user.getEmail(), user.getRole(),user.getId());
    }


    public UserResponse getProfile(
            String email
    ) {
        return userClient.getProfile(email);
    }
//
//    public UserResponse updateProfile(UserRequest request) {
//        System.out.println("p-s-u");
////        System.out.println("Auth email: " + request.getHeader("X-User-Email"));
//        return userClient.updateProfile(request);
//    }

// 1. SEND OTP
public String forgotPassword(String email) {

    if (!userClient.existsByEmail(email)) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
    }
    System.out.println(email);
    String otp = otpService.generateOtp(email);
    System.out.println("otp: "+otp);
    emailService.sendOtp(email, otp);

    return "OTP sent successfully";
}

    // 2. VERIFY OTP → RETURN TOKEN
    public ResetTokenResponse verifyOtp(String email, String otp) {

        if (!otpService.validateOtp(email, otp)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid OTP");
        }

        String token = resetTokenService.generateToken(email);

        otpService.clearOtp(email);

        return new ResetTokenResponse(token);
    }

    // 3. RESET PASSWORD
    public String resetPassword(ResetPasswordRequest req) {

        if (!req.getNewPassword().equals(req.getConfirmPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Passwords do not match");
        }

        String email = resetTokenService.validateToken(req.getResetToken());

        if (email == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid token");
        }

        String encodedPassword = passwordEncoder.encode(req.getNewPassword());

        userClient.resetPassword(email, encodedPassword);

        resetTokenService.clearToken(req.getResetToken());

        return "Password reset successful";
    }
}