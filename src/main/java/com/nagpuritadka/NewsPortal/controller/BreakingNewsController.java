package com.nagpuritadka.NewsPortal.controller;

import com.nagpuritadka.NewsPortal.dto.APIResponseDto;
import com.nagpuritadka.NewsPortal.model.BreakingNews;
import com.nagpuritadka.NewsPortal.service.BreakingNewsService;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/breaking-news")
@RequiredArgsConstructor
public class BreakingNewsController {

    private final BreakingNewsService breakingNewsService;

    // Create breaking news
    @PostMapping
    public APIResponseDto<BreakingNews> createBreakingNews(@RequestBody BreakingNews news) {
        return breakingNewsService.createBreakingNews(news);
    }

    // Update breaking news
    @PutMapping("/{id}")
    public APIResponseDto<BreakingNews> updateBreakingNews(@PathVariable Long id, @RequestBody BreakingNews news) {
        return breakingNewsService.updateBreakingNews(id, news);
    }

    // Delete breaking news
    @DeleteMapping("/{id}")
    public APIResponseDto<Void> deleteBreakingNews(@PathVariable Long id) {
        return breakingNewsService.deleteBreakingNews(id);
    }

    // Get breaking news by ID
    @GetMapping("/{id}")
    public APIResponseDto<BreakingNews> getBreakingNewsById(@PathVariable Long id) {
        return breakingNewsService.getBreakingNewsById(id);
    }

    // Get latest breaking news with pagination
    @GetMapping("/latest")
    public APIResponseDto<List<BreakingNews>> getLatestBreakingNews(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return breakingNewsService.getLatestBreakingNews(pageable);
    }

    // Get breaking news linked to a specific article with pagination
    @GetMapping("/article/{articleId}")
    public APIResponseDto<List<BreakingNews>> getBreakingNewsByArticle(
            @PathVariable Long articleId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return breakingNewsService.getBreakingNewsByArticleId(articleId, pageable);
    }
}
