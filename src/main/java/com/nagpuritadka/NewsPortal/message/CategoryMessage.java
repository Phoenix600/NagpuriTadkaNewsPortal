package com.nagpuritadka.NewsPortal.message;

import lombok.Getter;

@Getter
public enum CategoryMessage {

    // Success Messages
    CREATED_SUCCESS("Category created successfully"),
    UPDATED_SUCCESS("Category updated successfully"),
    DELETED_SUCCESS("Category deleted successfully"),
    FETCHED_SUCCESS("Category fetched successfully"),
    LIST_FETCHED_SUCCESS("Categories fetched successfully"),

    // Error Messages
    NOT_FOUND("Category not found"),
    DUPLICATE_NAME("Category with this name already exists");

    private final String message;

    CategoryMessage(String message) {
        this.message = message;
    }
	
}
