package com.job_portal.user_service.service;

import com.job_portal.user_service.dto.RegisterRequest;
import com.job_portal.user_service.entity.User;
import com.job_portal.user_service.mapper.UserMapper;
import com.job_portal.user_service.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    // 1. MOCK THE DATABASE AND HELPERS
    @Mock
    private UserRepository repo;

    @Mock
    private UserMapper userMapper;

    @Mock
    private BCryptPasswordEncoder encoder;

    // 2. INJECT MOCKS INTO REAL USER SERVICE
    @InjectMocks
    private UserService userService;

    @Test
    void testRegister_Success() {
        // ARRANGE: Fake registration payload
        RegisterRequest req = new RegisterRequest();
        req.setName("Garv");
        req.setEmail("garv@company.com");
        req.setPassword("password123");
        req.setRole("Job Seeker");
        req.setPhone("9876543210");

        // The database should say the email doesn't exist yet
        when(repo.findByEmail("garv@company.com")).thenReturn(Optional.empty());
        when(encoder.encode("password123")).thenReturn("encoded_pass");

        // ACT: Attempt to register
        String response = userService.register(req);

        // ASSERT: Checks that registration succeeded and the real code called the DB save method
        assertEquals("User Registered Successfully", response);
        verify(repo, times(1)).findByEmail("garv@company.com");
        verify(encoder, times(1)).encode("password123");
        verify(repo, times(1)).save(any(User.class));  // Ensures the database save was attempted
    }

    @Test
    void testRegister_EmailExists_ThrowsException() {
        // ARRANGE: Registration payload where email already exists
        RegisterRequest req = new RegisterRequest();
        req.setEmail("existing@company.com");

        when(repo.findByEmail("existing@company.com")).thenReturn(Optional.of(new User()));

        // ACT & ASSERT: Must catch the exception gracefully
        Exception exception = assertThrows(RuntimeException.class, () -> {
            userService.register(req);
        });

        assertEquals("Email already exists", exception.getMessage());
        verify(repo, times(1)).findByEmail("existing@company.com");
        verify(repo, never()).save(any(User.class)); // Ensures it didn't overwrite the existing user!
    }
}
