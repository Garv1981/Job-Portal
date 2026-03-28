package com.example.resume_service.exception;

//public class ResourceNotFoundException {
//}

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String msg) {
        super(msg);
    }
}