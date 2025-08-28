package com.nagpuritadka.NewsPortal.dto;

import lombok.*;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArticleDto {
    private Long id;
    private String title;
    private String content;
    private Long authorId;
    private Long categoryId;
    private Set<String> tags;
    private Long views;
    private String status;
}
