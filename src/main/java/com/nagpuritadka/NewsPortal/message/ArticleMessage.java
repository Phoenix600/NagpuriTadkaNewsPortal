package com.nagpuritadka.NewsPortal.message;

public enum ArticleMessage {
	
	// Success Messages
	CREATED("Article created successfully"),
	UPDATED("Article updated successfully"),
	DELETED("Article deleted successfully"),
	FETCHED("Article fetched successfully"),
	LIST_FETCHED("Articles fetched successfully"),
	
	// Error Messages
	NOT_FOUND("Article not found"),
	INVALID_STATUS("Invalid article status"),
	DUPLICATE_TITLE("Article with this title already exists");
	
	private final String message;
	
	ArticleMessage(String message) {
		this.message = message;
	}
	
	public String getMessage() {
		return message;
	}
}
