package com.nagpuritadka.NewsPortal.mapper;

import com.nagpuritadka.NewsPortal.dto.ArticleDto;
import com.nagpuritadka.NewsPortal.model.Article;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ArticleMapper {
	
    ArticleDto toDto(Article article);
    Article toEntity(ArticleDto dto);

}
