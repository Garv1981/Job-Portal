package com.job_portal.notification_service.service;

import com.job_portal.notification_service.dto.NotificationRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    // 1. MOCK THE EMAIL SENDER SO WE DON'T SPAM REAL EMAILS
    @Mock
    private EmailService emailService;

    // 2. INJECT INTO OUR REAL SERVICE
    @InjectMocks
    private NotificationService notificationService;

    @Test
    void testSendNotification_FormatsAndSendsEmail() {
        // ARRANGE: Fake event coming from Kafka
        NotificationRequest req = new NotificationRequest();
        req.setEmail("applicant@test.com");
        req.setUserName("John Doe");
        req.setJobTitle("Software Engineer");
        req.setCompany("Tech Corp");

        // ACT: Call the service
        String response = notificationService.send(req);

        // ASSERT: Verify response and that EmailService was specifically called
        assertEquals("Notification sent successfully", response);

        // Use ArgumentCaptor to capture the generated HTML text and ensure it merged data correctly
        ArgumentCaptor<String> htmlCaptor = ArgumentCaptor.forClass(String.class);
        verify(emailService, times(1)).sendEmail(eq("applicant@test.com"), htmlCaptor.capture());

        String generatedHtml = htmlCaptor.getValue();
        assertTrue(generatedHtml.contains("John Doe"));
        assertTrue(generatedHtml.contains("Software Engineer"));
        assertTrue(generatedHtml.contains("Tech Corp"));
    }
}
