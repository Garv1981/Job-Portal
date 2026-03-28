package com.job_portal.auth_service.service;

//public class EmailService {
//}

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

//    public void sendOtp(String email, String otp) {
//
//        SimpleMailMessage message = new SimpleMailMessage();
//
//        message.setTo(email);
//        message.setSubject("Password Reset OTP");
//
//        message.setText("Your OTP is: " + otp + "\nValid for 5 minutes.");
//
//        System.out.println(message);
//        mailSender.send(message);
//        System.out.println("mail send successfully from device");
//    }

    public void sendOtp(String email, String otp) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom("nikhil20092003@gmail.com"); // ✅ ADD THIS
        message.setTo(email);
        message.setSubject("Password Reset OTP");

        message.setText("Your OTP is: " + otp + "\nValid for 5 minutes.");

        System.out.println("email: "+message);
//        mailSender.send(message);
        try {
            mailSender.send(message);
        } catch (Exception e) {
            e.printStackTrace(); // 🔥 IMPORTANT
            throw new RuntimeException("Email sending failed: " + e.getMessage());
        }
        System.out.println("mail sent successfully");
    }
}