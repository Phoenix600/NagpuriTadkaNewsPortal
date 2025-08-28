package com.nagpuritadka.NewsPortal.controller;

import com.nagpuritadka.NewsPortal.dto.APIResponseDto;
import com.nagpuritadka.NewsPortal.model.Author;
import com.nagpuritadka.NewsPortal.service.AuthorService;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    // Create author
    @PostMapping
    public APIResponseDto<Author> createAuthor(@RequestBody Author author) {
        return authorService.createAuthor(author);
    }

    // Update author
    @PutMapping("/{id}")
    public APIResponseDto<Author> updateAuthor(@PathVariable Long id, @RequestBody Author author) {
        return authorService.updateAuthor(id, author);
    }

    // Delete author
    @DeleteMapping("/{id}")
    public APIResponseDto<Void> deleteAuthor(@PathVariable Long id) {
        return authorService.deleteAuthor(id);
    }

    // Get author by ID
    @GetMapping("/{id}")
    public APIResponseDto<Author> getAuthorById(@PathVariable Long id) {
        return authorService.getAuthorById(id);
    }

    // Search authors by name with pagination
    @GetMapping("/search")
    public APIResponseDto<List<Author>> searchAuthorsByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return authorService.searchAuthorsByName(name, pageable);
    }
	
	@GetMapping("/top")
	public APIResponseDto<List<Author>> getTopAuthors(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size
	) {
		Pageable pageable = PageRequest.of(page, size, Sort.by("articles.size").descending());
		return authorService.getTopAuthorsByArticleCount(pageable);
	}

    // Get all authors with pagination
    @GetMapping
    public APIResponseDto<List<Author>> getAllAuthors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        return authorService.getAllAuthors(pageable);
    }
}
