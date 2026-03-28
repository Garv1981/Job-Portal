//package com.job_portal.notification_service.service;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class EmailService {
//
//    private final JavaMailSender mailSender;
//
//    public void sendEmail(String to, String message) {
//
//        SimpleMailMessage mail = new SimpleMailMessage();
//
//        mail.setTo(to);
////        mail.setSubject("Job Portal Notification");
//        mail.setSubject("Application Submitted Successfully 🎉");
//        mail.setText(message,true);
//
//        mailSender.send(mail);
//    }
//}

package com.job_portal.notification_service.service;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendEmail(String to, String htmlContent) {

        try {
            // ✅ Create MIME message
            MimeMessage message = mailSender.createMimeMessage();

            // true = multipart (needed for HTML)
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(to);
            helper.setSubject("Application Submitted Successfully 🎉");

            // ✅ IMPORTANT: true → tells it's HTML
            helper.setText(htmlContent, true);

            // send mail
            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException("Failed to send email", e);
        }
    }
}