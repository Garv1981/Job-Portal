package com.job_portal.auth_service.service;

import com.job_portal.auth_service.client.UserClient;
import com.job_portal.auth_service.dto.LoginRequest;
import com.job_portal.auth_service.dto.UserAuthResponse;
import com.job_portal.auth_service.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    // 1. MOCK ALL DEPENDENCIES
    @Mock
    private UserClient userClient;

    @Mock
    private BCryptPasswordEncoder encoder;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @Mock
    private OtpService otpService;

    @Mock
    private ResetTokenService resetTokenService;

    @Mock
    private EmailService emailService;

    // 2. INJECT THEM INTO THE REAL SERVICE
    @InjectMocks
    private AuthService authService;

    @Test
    void testLogin_Success() {
        // ARRANGE: Setup fake login request
        LoginRequest req = new LoginRequest();
        req.setEmail("test@company.com");
        req.setPassword("password123");

        // Setup fake response from the UserClient Feign Call
        UserAuthResponse fakeUser = new UserAuthResponse();
        fakeUser.setId(1L);
        fakeUser.setEmail("test@company.com");
        fakeUser.setPassword("encoded_password");
        fakeUser.setRole("Recruiter");

        when(userClient.getUserByEmail("test@company.com")).thenReturn(fakeUser);
        when(encoder.matches("password123", "encoded_password")).thenReturn(true);
        when(jwtService.generateToken("test@company.com", "Recruiter", 1L)).thenReturn("fake-jwt-token");

        // ACT: Call actual login method
        String token = authService.login(req);

        // ASSERT: Verify it returns the correct fake JWT token and that services were called correctly
        assertEquals("fake-jwt-token", token);
        verify(userClient, times(1)).getUserByEmail("test@company.com");
        verify(encoder, times(1)).matches("password123", "encoded_password");
    }

    @Test
    void testLogin_InvalidCredentials_ThrowsException() {
        // ARRANGE: User that does not exist 
        LoginRequest req = new LoginRequest();
        req.setEmail("wrong@company.com");
        req.setPassword("wrong123");

        when(userClient.getUserByEmail("wrong@company.com")).thenReturn(null);

        // ACT & ASSERT: We expect a RuntimeException
        Exception exception = assertThrows(RuntimeException.class, () -> {
            authService.login(req);
        });

        assertEquals("Invalid credentials", exception.getMessage());
        verify(userClient, times(1)).getUserByEmail("wrong@company.com");
    }
}
