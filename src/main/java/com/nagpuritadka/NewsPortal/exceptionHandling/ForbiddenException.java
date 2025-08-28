package com.nagpuritadka.NewsPortal.exceptionHandling;

public class ForbiddenException extends RuntimeException {

    public ForbiddenException(String message) {
        super(message);
    }
}
