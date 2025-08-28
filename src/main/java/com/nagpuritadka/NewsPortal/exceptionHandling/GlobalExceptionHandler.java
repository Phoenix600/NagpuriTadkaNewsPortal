package com.nagpuritadka.NewsPortal.exceptionHandling;

import com.nagpuritadka.NewsPortal.message.AuthMessage;
import com.nagpuritadka.NewsPortal.message.ValidationMessage;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.nagpuritadka.NewsPortal.dto.APIResponseDto;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
/**
 * File Name: GlobalExceptionHandler.java
 * Entity: GlobalExceptionHandler
 * Package: com.nagpuritadka.NewsPortal.exceptionHandling
 * Author: pranayramteke
 * Date: 27/08/25
 * Description:
 */

@RestControllerAdvice
public class GlobalExceptionHandler
{
	// ===== Resource Not Found =====
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<APIResponseDto<ErrorDetails>> handleResourceNotFound(ResourceNotFoundException ex,
	                                                                           HttpServletRequest request) {
		ErrorDetails error = new ErrorDetails(
				LocalDateTime.now(),
				ex.getMessage(),
				request.getRequestURI(),
				"RESOURCE_NOT_FOUND"
		);
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(new APIResponseDto<>(false, ex.getMessage(), error));
	}
	
	// ===== Bad Request =====
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<APIResponseDto<ErrorDetails>> handleBadRequest(BadRequestException ex,
	                                                                     HttpServletRequest request) {
		ErrorDetails error = new ErrorDetails(
				LocalDateTime.now(),
				ex.getMessage(),
				request.getRequestURI(),
				"BAD_REQUEST"
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new APIResponseDto<>(false, ex.getMessage(), error));
	}
	
	// ===== Unauthorized =====
	@ExceptionHandler(UnauthorizedAccessException.class)
	public ResponseEntity<APIResponseDto<ErrorDetails>> handleUnauthorized(UnauthorizedAccessException ex,
	                                                                       HttpServletRequest request) {
		ErrorDetails error = new ErrorDetails(
				LocalDateTime.now(),
				ex.getMessage(),
				request.getRequestURI(),
				"UNAUTHORIZED"
		);
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				.body(new APIResponseDto<>(false, AuthMessage.UNAUTHORIZED.getMessage(), error));
	}
	
	// ===== Forbidden =====
	@ExceptionHandler(ForbiddenException.class)
	public ResponseEntity<APIResponseDto<ErrorDetails>> handleForbidden(ForbiddenException ex,
	                                                                    HttpServletRequest request) {
		ErrorDetails error = new ErrorDetails(
				LocalDateTime.now(),
				ex.getMessage(),
				request.getRequestURI(),
				"FORBIDDEN"
		);
		return ResponseEntity.status(HttpStatus.FORBIDDEN)
				.body(new APIResponseDto<>(false, AuthMessage.FORBIDDEN.getMessage(), error));
	}
	
	// ===== Conflict =====
	@ExceptionHandler(ConflictException.class)
	public ResponseEntity<APIResponseDto<ErrorDetails>> handleConflict(ConflictException ex,
	                                                                   HttpServletRequest request) {
		ErrorDetails error = new ErrorDetails(
				LocalDateTime.now(),
				ex.getMessage(),
				request.getRequestURI(),
				"CONFLICT"
		);
		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(new APIResponseDto<>(false, ValidationMessage.DUPLICATE_ENTRY.getMessage(), error));
	}
	
	// ===== Validation Errors =====
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<APIResponseDto<ErrorDetails>> handleValidationErrors(MethodArgumentNotValidException ex,
	                                                                           HttpServletRequest request) {
		Map<String, String> fieldErrors = new HashMap<>();
		ex.getBindingResult().getFieldErrors()
				.forEach(error -> fieldErrors.put(error.getField(), error.getDefaultMessage()));
		
		ErrorDetails error = new ErrorDetails(
				LocalDateTime.now(),
				"Validation failed: " + fieldErrors.toString(),
				request.getRequestURI(),
				"VALIDATION_ERROR"
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new APIResponseDto<>(false, ValidationMessage.VALIDATION_FAILED.getMessage(), error));
	}
	
	// ===== Generic Exception =====
	@ExceptionHandler(Exception.class)
	public ResponseEntity<APIResponseDto<ErrorDetails>> handleGenericException(Exception ex,
	                                                                           HttpServletRequest request) {
		ErrorDetails error = new ErrorDetails(
				LocalDateTime.now(),
				ex.getMessage(),
				request.getRequestURI(),
				"INTERNAL_SERVER_ERROR"
		);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new APIResponseDto<>(false, "An unexpected error occurred", error));
	}
}
