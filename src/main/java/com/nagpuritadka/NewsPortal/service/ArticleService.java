package com.nagpuritadka.NewsPortal.service;

import com.nagpuritadka.NewsPortal.dto.APIResponseDto;
import com.nagpuritadka.NewsPortal.model.Article;
import com.nagpuritadka.NewsPortal.model.Article.Status;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

public interface ArticleService {

    // Create article
    APIResponseDto<Article> createArticle(Article article);

    // Update article
    APIResponseDto<Article> updateArticle(Long id, Article article);

    // Delete article
    APIResponseDto<Void> deleteArticle(Long id);

    // Get article by ID
    APIResponseDto<Article> getArticleById(Long id);

    // Get articles by status with pagination
    APIResponseDto<List<Article>> getArticlesByStatus(Status status, Pageable pageable);

    // Get articles by category name with pagination
    APIResponseDto<List<Article>> getArticlesByCategory(String categoryName, Pageable pageable);

    // Get articles by author name with pagination
    APIResponseDto<List<Article>> getArticlesByAuthor(String authorName, Pageable pageable);

    // Get articles by tag with pagination
    APIResponseDto<List<Article>> getArticlesByTag(String tag, Pageable pageable);

    // Search articles by title with pagination
    APIResponseDto<List<Article>> searchArticlesByTitle(String keyword, Pageable pageable);

    // Search articles by content with pagination
    APIResponseDto<List<Article>> searchArticlesByContent(String keyword, Pageable pageable);

    // Get top viewed articles with pagination
    APIResponseDto<List<Article>> getTopViewedArticles(Pageable pageable);

    // Get recent published articles since a specific date with pagination
    APIResponseDto<List<Article>> getRecentPublishedArticles(LocalDateTime recentDate, Pageable pageable);

    // Get articles within a date range with pagination
    APIResponseDto<List<Article>> getArticlesByDateRange(LocalDateTime startDate, LocalDateTime endDate, Pageable pageable);
}
