package com.nagpuritadka.NewsPortal.service;

import com.nagpuritadka.NewsPortal.dto.APIResponseDto;
import com.nagpuritadka.NewsPortal.model.BreakingNews;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BreakingNewsService {

    // Create breaking news
    APIResponseDto<BreakingNews> createBreakingNews(BreakingNews breakingNews);

    // Update breaking news
    APIResponseDto<BreakingNews> updateBreakingNews(Long id, BreakingNews breakingNews);

    // Delete breaking news
    APIResponseDto<Void> deleteBreakingNews(Long id);

    // Get breaking news by ID
    APIResponseDto<BreakingNews> getBreakingNewsById(Long id);

    // Get latest breaking news with pagination
    APIResponseDto<List<BreakingNews>> getLatestBreakingNews(Pageable pageable);

    // Get breaking news linked to a specific article with pagination
    APIResponseDto<List<BreakingNews>> getBreakingNewsByArticleId(Long articleId, Pageable pageable);
}
