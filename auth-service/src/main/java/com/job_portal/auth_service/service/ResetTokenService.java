package com.job_portal.auth_service.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class ResetTokenService {

    private final Map<String, String> tokenStore = new HashMap<>();
    private final Map<String, Long> expiryStore = new HashMap<>();

    public String generateToken(String email) {

        String token = UUID.randomUUID().toString();

        tokenStore.put(token, email);
        expiryStore.put(token, System.currentTimeMillis() + 10 * 60 * 1000);

        return token;
    }

    public String validateToken(String token) {

        if (!tokenStore.containsKey(token)) return null;

        if (System.currentTimeMillis() > expiryStore.get(token)) {
            tokenStore.remove(token);
            return null;
        }

        return tokenStore.get(token);
    }

    public void clearToken(String token) {
        tokenStore.remove(token);
        expiryStore.remove(token);
    }
}