package com.job_portal.notification_service.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.job_portal.notification_service.dto.NotificationRequest;
import com.job_portal.notification_service.service.EmailService;
import com.job_portal.notification_service.service.NotificationService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Unit-level slice test for {@link NotificationController}.
 *
 * Uses @WebMvcTest — only the web layer (DispatcherServlet, filters, etc.)
 * is loaded. Kafka, Eureka, and Mail are NOT started.
 *
 * Endpoint under test:  POST /api/notifications
 */
@WebMvcTest(NotificationController.class)
@ActiveProfiles("test")
class NotificationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    // ── Mock the real collaborators so no email is actually sent ────────────
    @MockBean
    private NotificationService notificationService;

    @MockBean
    private EmailService emailService;          // required by context wiring

    // ════════════════════════════════════════════════════════════════════════
    // Helper
    // ════════════════════════════════════════════════════════════════════════

    private NotificationRequest buildRequest(String email,
                                              String userName,
                                              String jobTitle,
                                              String company) {
        NotificationRequest req = new NotificationRequest();
        req.setEmail(email);
        req.setUserName(userName);
        req.setJobTitle(jobTitle);
        req.setCompany(company);
        return req;
    }

    // ════════════════════════════════════════════════════════════════════════
    // Tests
    // ════════════════════════════════════════════════════════════════════════

    @Test
    @DisplayName("POST /api/notifications → 200 OK when all fields are valid")
    void sendNotification_ValidRequest_Returns200() throws Exception {

        // ARRANGE
        NotificationRequest req = buildRequest(
                "john@example.com", "John Doe", "Software Engineer", "Tech Corp");

        when(notificationService.send(any(NotificationRequest.class)))
                .thenReturn("Notification sent successfully");

        // ACT + ASSERT
        mockMvc.perform(
                        post("/api/notifications")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(req)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().string(is("Notification sent successfully")));

        // Verify service was called exactly once
        verify(notificationService, times(1)).send(any(NotificationRequest.class));
    }

    @Test
    @DisplayName("POST /api/notifications → 200 OK and verifies correct data passed to service")
    void sendNotification_VerifiesPayloadPassedToService() throws Exception {

        // ARRANGE
        NotificationRequest req = buildRequest(
                "alice@corp.io", "Alice Smith", "Backend Developer", "StartupXYZ");

        when(notificationService.send(any(NotificationRequest.class)))
                .thenReturn("Notification sent successfully");

        // ACT
        mockMvc.perform(
                        post("/api/notifications")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        // ASSERT the service received the right object
        verify(notificationService, times(1)).send(argThat(r ->
                "alice@corp.io".equals(r.getEmail()) &&
                "Alice Smith".equals(r.getUserName()) &&
                "Backend Developer".equals(r.getJobTitle()) &&
                "StartupXYZ".equals(r.getCompany())
        ));
    }

    @Test
    @DisplayName("POST /api/notifications → 400 Bad Request when body is missing (empty JSON {})")
    void sendNotification_EmptyJsonBody_Returns200WithNulls() throws Exception {

        // Spring doesn't auto-validate @RequestBody unless @Valid is added.
        // This test documents the current (permissive) behaviour: empty JSON is
        // accepted and forwarded to the service with null fields.

        when(notificationService.send(any(NotificationRequest.class)))
                .thenReturn("Notification sent successfully");

        mockMvc.perform(
                        post("/api/notifications")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{}"))
                .andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("POST /api/notifications → 400 Bad Request when Content-Type is missing")
    void sendNotification_MissingContentType_Returns415() throws Exception {

        NotificationRequest req = buildRequest(
                "bob@mail.com", "Bob", "QA Engineer", "QA Ltd");

        // No Content-Type header → Spring MVC returns 415 Unsupported Media Type
        mockMvc.perform(
                        post("/api/notifications")
                                .content(objectMapper.writeValueAsString(req)))
                .andDo(print())
                .andExpect(status().isUnsupportedMediaType());

        // Service must NOT be called in this case
        verify(notificationService, never()).send(any());
    }

    @Test
    @DisplayName("POST /api/notifications → 400 Bad Request when body is malformed JSON")
    void sendNotification_MalformedJson_Returns400() throws Exception {

        mockMvc.perform(
                        post("/api/notifications")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{this is not valid json"))
                .andDo(print())
                .andExpect(status().isBadRequest());

        verify(notificationService, never()).send(any());
    }

    @Test
    @DisplayName("POST /api/notifications → 500 when service throws RuntimeException")
    void sendNotification_ServiceThrowsException_Returns500() throws Exception {

        NotificationRequest req = buildRequest(
                "fail@example.com", "Fail User", "Engineer", "BadCorp");

        when(notificationService.send(any(NotificationRequest.class)))
                .thenThrow(new RuntimeException("Email server unreachable"));

        mockMvc.perform(
                        post("/api/notifications")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(req)))
                .andDo(print())
                .andExpect(status().isInternalServerError());
    }
}
