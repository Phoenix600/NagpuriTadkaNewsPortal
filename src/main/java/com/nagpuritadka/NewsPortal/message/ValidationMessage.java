package com.nagpuritadka.NewsPortal.message;

public enum ValidationMessage {

    VALIDATION_FAILED("Request validation failed"),
    INVALID_INPUT("Invalid input provided"),
    DUPLICATE_ENTRY("Duplicate entry detected");

    private final String message;

    ValidationMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
