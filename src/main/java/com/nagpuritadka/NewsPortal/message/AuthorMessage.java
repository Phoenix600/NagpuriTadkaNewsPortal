package com.nagpuritadka.NewsPortal.message;

public enum AuthorMessage {

    // CRUD Success Messages
    CREATED("Author created successfully"),
    UPDATED("Author updated successfully"),
    DELETED("Author deleted successfully"),
    FETCHED("Author(s) fetched successfully"),

    // Error Messages
    NOT_FOUND("Author not found"),
    EMAIL_ALREADY_EXISTS("Author with this email already exists"),
    NAME_ALREADY_EXISTS("Author with this name already exists");

    private final String message;

    AuthorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
