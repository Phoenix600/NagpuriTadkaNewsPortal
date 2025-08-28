package com.nagpuritadka.NewsPortal.message;

public enum AuthMessage {

    // Success Messages
    LOGIN_SUCCESS("User logged in successfully"),
    LOGOUT_SUCCESS("User logged out successfully"),

    // Error Messages
    UNAUTHORIZED("User is not logged in"),
    FORBIDDEN("You do not have permission to perform this action"),
    INVALID_CREDENTIALS("Invalid username or password");

    private final String message;

    AuthMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
