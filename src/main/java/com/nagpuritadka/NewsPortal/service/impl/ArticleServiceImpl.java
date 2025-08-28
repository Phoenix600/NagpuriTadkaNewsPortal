package com.nagpuritadka.NewsPortal.service.impl;

import com.nagpuritadka.NewsPortal.dto.APIResponseDto;
import com.nagpuritadka.NewsPortal.message.ArticleMessage;
import com.nagpuritadka.NewsPortal.exceptionHandling.ResourceNotFoundException;
import com.nagpuritadka.NewsPortal.model.Article;
import com.nagpuritadka.NewsPortal.model.Article.Status;
import com.nagpuritadka.NewsPortal.repository.ArticleRepository;
import com.nagpuritadka.NewsPortal.service.ArticleService;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {

    private final ArticleRepository articleRepository;

    @Override
    public APIResponseDto<Article> createArticle(Article article) {
        Article saved = articleRepository.save(article);
        return new APIResponseDto<>(true, ArticleMessage.CREATED.getMessage(), saved);
    }

    @Override
    public APIResponseDto<Article> updateArticle(Long id, Article article) {
        Article existing = articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ArticleMessage.NOT_FOUND.getMessage()));

        existing.setTitle(article.getTitle());
        existing.setContent(article.getContent());
        existing.setCategory(article.getCategory());
        existing.setAuthor(article.getAuthor());
        existing.setTags(article.getTags());
        existing.setStatus(article.getStatus());
        existing.setViews(article.getViews());

        Article updated = articleRepository.save(existing);
        return new APIResponseDto<>(true, ArticleMessage.UPDATED.getMessage(), updated);
    }

    @Override
    public APIResponseDto<Void> deleteArticle(Long id) {
        Article existing = articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ArticleMessage.NOT_FOUND.getMessage()));
        articleRepository.delete(existing);
        return new APIResponseDto<>(true, ArticleMessage.DELETED.getMessage(), null);
    }

    @Override
    public APIResponseDto<Article> getArticleById(Long id) {
        Article existing = articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ArticleMessage.NOT_FOUND.getMessage()));
        return new APIResponseDto<>(true, ArticleMessage.FETCHED.getMessage(), existing);
    }

    @Override
    public APIResponseDto<List<Article>> getArticlesByStatus(Status status, Pageable pageable) {
        Page<Article> page = articleRepository.findByStatus(status, pageable);
        return new APIResponseDto<>(true, ArticleMessage.LIST_FETCHED.getMessage(), page.getContent());
    }

    @Override
    public APIResponseDto<List<Article>> getArticlesByCategory(String categoryName, Pageable pageable) {
        Page<Article> page = articleRepository.findByCategory_Name(categoryName, pageable);
        return new APIResponseDto<>(true, ArticleMessage.LIST_FETCHED.getMessage(), page.getContent());
    }

    @Override
    public APIResponseDto<List<Article>> getArticlesByAuthor(String authorName, Pageable pageable) {
        Page<Article> page = articleRepository.findByAuthor_Name(authorName, pageable);
        return new APIResponseDto<>(true, ArticleMessage.LIST_FETCHED.getMessage(), page.getContent());
    }

    @Override
    public APIResponseDto<List<Article>> getArticlesByTag(String tag, Pageable pageable) {
        Page<Article> page = articleRepository.findByTagsContaining(tag, pageable);
        return new APIResponseDto<>(true, ArticleMessage.LIST_FETCHED.getMessage(), page.getContent());
    }

    @Override
    public APIResponseDto<List<Article>> searchArticlesByTitle(String keyword, Pageable pageable) {
        Page<Article> page = articleRepository.searchByTitle(keyword, pageable);
        return new APIResponseDto<>(true, ArticleMessage.LIST_FETCHED.getMessage(), page.getContent());
    }

    @Override
    public APIResponseDto<List<Article>> searchArticlesByContent(String keyword, Pageable pageable) {
        Page<Article> page = articleRepository.searchByContent(keyword, pageable);
        return new APIResponseDto<>(true, ArticleMessage.LIST_FETCHED.getMessage(), page.getContent());
    }

    @Override
    public APIResponseDto<List<Article>> getTopViewedArticles(Pageable pageable) {
        Page<Article> page = articleRepository.findTopViewedArticles(pageable);
        return new APIResponseDto<>(true, ArticleMessage.LIST_FETCHED.getMessage(), page.getContent());
    }

    @Override
    public APIResponseDto<List<Article>> getRecentPublishedArticles(LocalDateTime recentDate, Pageable pageable) {
        Page<Article> page = articleRepository.findRecentPublishedArticles(recentDate, pageable);
        return new APIResponseDto<>(true, ArticleMessage.LIST_FETCHED.getMessage(), page.getContent());
    }

    @Override
    public APIResponseDto<List<Article>> getArticlesByDateRange(LocalDateTime startDate, LocalDateTime endDate, Pageable pageable) {
        Page<Article> page = articleRepository.findArticlesByDateRange(startDate, endDate, pageable);
        return new APIResponseDto<>(true, ArticleMessage.LIST_FETCHED.getMessage(), page.getContent());
    }
}
