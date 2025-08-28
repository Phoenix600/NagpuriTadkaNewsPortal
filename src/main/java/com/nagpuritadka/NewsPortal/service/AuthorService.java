package com.nagpuritadka.NewsPortal.service;

import com.nagpuritadka.NewsPortal.dto.APIResponseDto;
import com.nagpuritadka.NewsPortal.model.Author;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AuthorService {

    APIResponseDto<Author> createAuthor(Author author);

    APIResponseDto<Author> updateAuthor(Long authorId, Author author);

    APIResponseDto<Void> deleteAuthor(Long authorId);

    APIResponseDto<Author> getAuthorById(Long authorId);

    APIResponseDto<List<Author>> getAllAuthors(Pageable pageable);

    APIResponseDto<List<Author>> searchAuthorsByName(String name, Pageable pageable);

    APIResponseDto<List<Author>> getTopAuthorsByArticleCount(Pageable pageable);
}
