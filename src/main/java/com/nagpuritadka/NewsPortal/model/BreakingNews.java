package com.nagpuritadka.NewsPortal.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BreakingNews extends BaseEntity {

    @Column(nullable = false)
    private String message;

    private Long articleId;
}
