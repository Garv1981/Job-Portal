package com.job_portal.auth_service.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class OtpService {

    private final Map<String, String> otpStore = new HashMap<>();
    private final Map<String, Long> expiryStore = new HashMap<>();

    public String generateOtp(String email) {
        String otp = String.valueOf((int)(Math.random() * 900000) + 100000);

        otpStore.put(email, otp);
        expiryStore.put(email, System.currentTimeMillis() + 5 * 60 * 1000);

        return otp;
    }

    public boolean validateOtp(String email, String otp) {

        if (!otpStore.containsKey(email)) return false;

        if (System.currentTimeMillis() > expiryStore.get(email)) {
            otpStore.remove(email);
            expiryStore.remove(email);
            return false;
        }

        return otpStore.get(email).equals(otp);
    }

    public void clearOtp(String email) {
        otpStore.remove(email);
        expiryStore.remove(email);
    }
}