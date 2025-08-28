package com.nagpuritadka.NewsPortal.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BreakingNewsDto {
    private Long id;
    private String message;
    private Long articleId;
}
