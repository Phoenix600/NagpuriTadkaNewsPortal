package com.nagpuritadka.NewsPortal.exceptionHandling;

public class UnauthorizedAccessException extends RuntimeException {

    public UnauthorizedAccessException(String message) {
        super(message);
    }
}
