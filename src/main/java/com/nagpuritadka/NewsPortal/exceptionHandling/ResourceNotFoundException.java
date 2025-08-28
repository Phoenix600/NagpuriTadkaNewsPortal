package com.nagpuritadka.NewsPortal.exceptionHandling;

import lombok.RequiredArgsConstructor;

/**
 * File Name: ResourceNotFoundException.java
 * Entity: ResourceNotFoundException
 * Package: com.nagpuritadka.NewsPortal.exceptionHandling
 * Author: pranayramteke
 * Date: 27/08/25
 * Description:
 */

@RequiredArgsConstructor
public class ResourceNotFoundException extends RuntimeException
{
	private final String message;
}
