package com.nagpuritadka.NewsPortal.message;

import lombok.Getter;

@Getter
public enum BreakingNewsMessage {
	
	// Success Messages
	CREATED("Breaking news created successfully"),
	UPDATED("Breaking news updated successfully"),
	DELETED("Breaking news deleted successfully"),
	FETCHED("Breaking news fetched successfully"),
	LIST_FETCHED("Breaking news list fetched successfully"),
	
	// Error Messages
	NOT_FOUND("Breaking news not found"),
	ALREADY_EXISTS("Breaking news for this article already exists");
	
	private final String message;
	
	BreakingNewsMessage(String message) {
		this.message = message;
	}
	
}
