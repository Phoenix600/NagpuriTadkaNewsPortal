package com.nagpuritadka.NewsPortal.mapper;

import com.nagpuritadka.NewsPortal.dto.AuthorDto;
import com.nagpuritadka.NewsPortal.model.Author;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
    AuthorDto toDto(Author author);
    Author toEntity(AuthorDto dto);
}
