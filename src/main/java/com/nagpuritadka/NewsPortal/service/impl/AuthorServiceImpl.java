package com.nagpuritadka.NewsPortal.service.impl;

import com.nagpuritadka.NewsPortal.dto.APIResponseDto;
import com.nagpuritadka.NewsPortal.message.AuthorMessage;
import com.nagpuritadka.NewsPortal.exceptionHandling.ConflictException;
import com.nagpuritadka.NewsPortal.exceptionHandling.ResourceNotFoundException;
import com.nagpuritadka.NewsPortal.model.Author;
import com.nagpuritadka.NewsPortal.repository.AuthorRepository;
import com.nagpuritadka.NewsPortal.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {
	
	private final AuthorRepository authorRepository;
	
	@Override
	public APIResponseDto<Author> createAuthor(Author author) {
		authorRepository.findByEmail(author.getEmail())
				.ifPresent(a -> { throw new ConflictException(AuthorMessage.EMAIL_ALREADY_EXISTS.getMessage()); });
		Author saved = authorRepository.save(author);
		return new APIResponseDto<>(true, AuthorMessage.CREATED.getMessage(), saved);
	}
	
	@Override
	public APIResponseDto<Author> updateAuthor(Long authorId, Author author) {
		Author existing = authorRepository.findById(authorId)
				.orElseThrow(() -> new ResourceNotFoundException(AuthorMessage.NOT_FOUND.getMessage()));
		
		existing.setName(author.getName());
		existing.setEmail(author.getEmail());
		existing.setBio(author.getBio());
		
		Author updated = authorRepository.save(existing);
		return new APIResponseDto<>(true, AuthorMessage.UPDATED.getMessage(), updated);
	}
	
	@Override
	public APIResponseDto<Void> deleteAuthor(Long authorId) {
		Author existing = authorRepository.findById(authorId)
				.orElseThrow(() -> new ResourceNotFoundException(AuthorMessage.NOT_FOUND.getMessage()));
		authorRepository.delete(existing);
		return new APIResponseDto<>(true, AuthorMessage.DELETED.getMessage(), null);
	}
	
	@Override
	public APIResponseDto<Author> getAuthorById(Long authorId) {
		Author existing = authorRepository.findById(authorId)
				.orElseThrow(() -> new ResourceNotFoundException(AuthorMessage.NOT_FOUND.getMessage()));
		return new APIResponseDto<>(true, AuthorMessage.FETCHED.getMessage(), existing);
	}
	
	@Override
	public APIResponseDto<List<Author>> getAllAuthors(Pageable pageable) {
		Page<Author> page = authorRepository.findAll(pageable);
		return new APIResponseDto<>(true, AuthorMessage.FETCHED.getMessage(), page.getContent());
	}
	
	@Override
	public APIResponseDto<List<Author>> searchAuthorsByName(String name, Pageable pageable) {
		Page<Author> page = authorRepository.searchByName(name, pageable);
		return new APIResponseDto<>(true, AuthorMessage.FETCHED.getMessage(), page.getContent());
	}
	
	@Override
	public APIResponseDto<List<Author>> getTopAuthorsByArticleCount(Pageable pageable) {
		Page<Author> page = authorRepository.findTopAuthorsByArticleCount(pageable);
		return new APIResponseDto<>(true, AuthorMessage.FETCHED.getMessage(), page.getContent());
	}
}
