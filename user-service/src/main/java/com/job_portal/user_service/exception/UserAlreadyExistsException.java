package com.job_portal.user_service.exception;

//public class UserAlreadyExistsException {
//}
//
//package com.jobportal.auth.exception;

public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException(String message) {
        super(message);
    }
}