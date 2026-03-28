package com.job_portal.auth_service.exception;

//public class EmailNotVerifiedException {
//}

public class EmailNotVerifiedException extends RuntimeException {
    public EmailNotVerifiedException(String message) {
        super(message);
    }
}