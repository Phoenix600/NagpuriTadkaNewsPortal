package com.nagpuritadka.NewsPortal.mapper;

import com.nagpuritadka.NewsPortal.dto.BreakingNewsDto;
import com.nagpuritadka.NewsPortal.model.BreakingNews;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BreakingNewsMapper {
    BreakingNewsDto toDto(BreakingNews breakingNews);
    BreakingNews toEntity(BreakingNewsDto dto);
}
