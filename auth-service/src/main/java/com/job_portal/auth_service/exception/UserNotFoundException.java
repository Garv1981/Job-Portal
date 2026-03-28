package com.job_portal.auth_service.exception;

//public class UserNotFoundException {
//}

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message) {
        super(message);
    }
}