package com.nagpuritadka.NewsPortal.mapper;

import com.nagpuritadka.NewsPortal.dto.CategoryDto;
import com.nagpuritadka.NewsPortal.model.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryDto toDto(Category category);
    Category toEntity(CategoryDto dto);
}
