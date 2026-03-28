package com.job_portal.auth_service.exception;

//public class InvalidCredentialsException {
//}

public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException(String message) {
        super(message);
    }
}