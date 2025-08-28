package com.nagpuritadka.NewsPortal.controller;

import com.nagpuritadka.NewsPortal.dto.APIResponseDto;
import com.nagpuritadka.NewsPortal.model.Article;
import com.nagpuritadka.NewsPortal.model.Article.Status;
import com.nagpuritadka.NewsPortal.service.ArticleService;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/articles")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;

    // Create article
    @PostMapping
    public APIResponseDto<Article> createArticle(@RequestBody Article article) {
        return articleService.createArticle(article);
    }

    // Update article
    @PutMapping("/{id}")
    public APIResponseDto<Article> updateArticle(@PathVariable Long id, @RequestBody Article article) {
        return articleService.updateArticle(id, article);
    }

    // Delete article
    @DeleteMapping("/{id}")
    public APIResponseDto<Void> deleteArticle(@PathVariable Long id) {
        return articleService.deleteArticle(id);
    }

    // Get article by ID
    @GetMapping("/{id}")
    public APIResponseDto<Article> getArticleById(@PathVariable Long id) {
        return articleService.getArticleById(id);
    }

    // Get articles by status with pagination
    @GetMapping("/status/{status}")
    public APIResponseDto<List<Article>> getArticlesByStatus(
            @PathVariable Status status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return articleService.getArticlesByStatus(status, pageable);
    }

    // Search articles by title with pagination
    @GetMapping("/search/title")
    public APIResponseDto<List<Article>> searchArticlesByTitle(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return articleService.searchArticlesByTitle(keyword, pageable);
    }

    // Search articles by content with pagination
    @GetMapping("/search/content")
    public APIResponseDto<List<Article>> searchArticlesByContent(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return articleService.searchArticlesByContent(keyword, pageable);
    }

    // Get top viewed articles
    @GetMapping("/top-viewed")
    public APIResponseDto<List<Article>> getTopViewedArticles(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("views").descending());
        return articleService.getTopViewedArticles(pageable);
    }

    // Get recent published articles
    @GetMapping("/recent")
    public APIResponseDto<List<Article>> getRecentPublishedArticles(
            @RequestParam String since, // e.g., "2025-08-27T00:00:00"
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        LocalDateTime recentDate = LocalDateTime.parse(since);
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return articleService.getRecentPublishedArticles(recentDate, pageable);
    }

    // Get articles in a date range
    @GetMapping("/range")
    public APIResponseDto<List<Article>> getArticlesByDateRange(
            @RequestParam String start,
            @RequestParam String end,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        LocalDateTime startDate = LocalDateTime.parse(start);
        LocalDateTime endDate = LocalDateTime.parse(end);
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return articleService.getArticlesByDateRange(startDate, endDate, pageable);
    }
}
