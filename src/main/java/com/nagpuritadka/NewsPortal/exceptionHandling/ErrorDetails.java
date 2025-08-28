package com.nagpuritadka.NewsPortal.exceptionHandling;

import lombok.*;

import java.time.LocalDateTime;

/**
 * File Name: ErrorMessageResponseDto.java
 * Entity: ErrorMessageResponseDto
 * Package: com.nagpuritadka.NewsPortal.dto
 * Author: pranayramteke
 * Date: 27/08/25
 * Description:
 */

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ErrorDetails
{
	private LocalDateTime timestamp;
	private String message;
	private String path;
	private String errorCode;
}