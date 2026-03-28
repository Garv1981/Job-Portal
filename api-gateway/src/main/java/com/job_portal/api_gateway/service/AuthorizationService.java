package com.job_portal.api_gateway.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AuthorizationService {

    private static final Map<String, List<String>> ROLE_ACCESS = Map.of(
            "RECRUITER",   List.of("/api/jobs", "/api/users", "/api/search", "/api/applications", "/api/notifications"),
            "JOB_SEEKER",  List.of("/api/jobs", "/api/applications", "/api/users", "/api/resumes", "/api/search", "/api/notifications"),
            "ADMIN",       List.of("/api/admin", "/api/users", "/api/search", "/api/analytics", "/api/notifications")
    );

public boolean isAuthorized(String path, String role) {
//    System.out.println("calling from resume: "+role+" path: "+path);
    List<String> allowedPaths = ROLE_ACCESS.get(role);
    if (allowedPaths == null) return false;
//    System.out.println("checking point: "+allowedPaths.stream().anyMatch(path::startsWith));
    return allowedPaths.stream().anyMatch(path::startsWith);
}
}