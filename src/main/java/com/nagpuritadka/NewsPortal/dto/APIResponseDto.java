package com.nagpuritadka.NewsPortal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * File Name: APIResponseDto.java
 * Entity: APIResponseDto
 * Package: com.nagpuritadka.NewsPortal.dto
 * Author: pranayramteke
 * Date: 27/08/25
 * Description:
 */

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class APIResponseDto<T>
{
	private Boolean status;
	private String message;
	private T data;
}
