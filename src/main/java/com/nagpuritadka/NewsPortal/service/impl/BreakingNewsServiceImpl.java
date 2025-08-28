package com.nagpuritadka.NewsPortal.service.impl;

import com.nagpuritadka.NewsPortal.dto.APIResponseDto;
import com.nagpuritadka.NewsPortal.message.BreakingNewsMessage;
import com.nagpuritadka.NewsPortal.exceptionHandling.ConflictException;
import com.nagpuritadka.NewsPortal.exceptionHandling.ResourceNotFoundException;
import com.nagpuritadka.NewsPortal.model.BreakingNews;
import com.nagpuritadka.NewsPortal.repository.BreakingNewsRepository;
import com.nagpuritadka.NewsPortal.service.BreakingNewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BreakingNewsServiceImpl implements BreakingNewsService {

    private final BreakingNewsRepository breakingNewsRepository;

    @Override
    public APIResponseDto<BreakingNews> createBreakingNews(BreakingNews breakingNews) {
        // Optional: Check for duplicate breaking news for same article
        if (breakingNews.getArticleId() != null) {
            breakingNewsRepository.findByArticleId(breakingNews.getArticleId(), Pageable.unpaged())
                    .stream()
                    .findAny()
                    .ifPresent(b -> { throw new ConflictException(BreakingNewsMessage.ALREADY_EXISTS.getMessage()); });
        }

        BreakingNews saved = breakingNewsRepository.save(breakingNews);
        return new APIResponseDto<>(true, BreakingNewsMessage.CREATED.getMessage(), saved);
    }

    @Override
    public APIResponseDto<BreakingNews> updateBreakingNews(Long id, BreakingNews breakingNews) {
        BreakingNews existing = breakingNewsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(BreakingNewsMessage.NOT_FOUND.getMessage()));

        existing.setMessage(breakingNews.getMessage());
        existing.setArticleId(breakingNews.getArticleId());

        BreakingNews updated = breakingNewsRepository.save(existing);
        return new APIResponseDto<>(true, BreakingNewsMessage.UPDATED.getMessage(), updated);
    }

    @Override
    public APIResponseDto<Void> deleteBreakingNews(Long id) {
        BreakingNews existing = breakingNewsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(BreakingNewsMessage.NOT_FOUND.getMessage()));
        breakingNewsRepository.delete(existing);
        return new APIResponseDto<>(true, BreakingNewsMessage.DELETED.getMessage(), null);
    }

    @Override
    public APIResponseDto<BreakingNews> getBreakingNewsById(Long id) {
        BreakingNews existing = breakingNewsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(BreakingNewsMessage.NOT_FOUND.getMessage()));
        return new APIResponseDto<>(true, BreakingNewsMessage.FETCHED.getMessage(), existing);
    }

    @Override
    public APIResponseDto<List<BreakingNews>> getLatestBreakingNews(Pageable pageable) {
        Page<BreakingNews> page = breakingNewsRepository.findLatestBreakingNews(pageable);
        return new APIResponseDto<>(true, BreakingNewsMessage.LIST_FETCHED.getMessage(), page.getContent());
    }

    @Override
    public APIResponseDto<List<BreakingNews>> getBreakingNewsByArticleId(Long articleId, Pageable pageable) {
        Page<BreakingNews> page = breakingNewsRepository.findByArticleId(articleId, pageable);
        return new APIResponseDto<>(true, BreakingNewsMessage.LIST_FETCHED.getMessage(), page.getContent());
    }
}
