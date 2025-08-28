package com.nagpuritadka.NewsPortal.service.impl;

import com.nagpuritadka.NewsPortal.dto.APIResponseDto;
import com.nagpuritadka.NewsPortal.message.CategoryMessage;
import com.nagpuritadka.NewsPortal.exceptionHandling.ConflictException;
import com.nagpuritadka.NewsPortal.exceptionHandling.ResourceNotFoundException;
import com.nagpuritadka.NewsPortal.model.Category;
import com.nagpuritadka.NewsPortal.repository.CategoryRepository;

import com.nagpuritadka.NewsPortal.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public APIResponseDto<Category> createCategory(Category category) {
        categoryRepository.findByName(category.getName())
                .ifPresent(c -> { throw new ConflictException(CategoryMessage.DUPLICATE_NAME.getMessage()); });
        Category saved = categoryRepository.save(category);
        return new APIResponseDto<>(true, CategoryMessage.CREATED_SUCCESS.getMessage(), saved);
    }

    @Override
    public APIResponseDto<Category> updateCategory(Long categoryId, Category category) {
        Category existing = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException(CategoryMessage.NOT_FOUND.getMessage()));

        existing.setName(category.getName());
        existing.setDescription(category.getDescription());

        Category updated = categoryRepository.save(existing);
        return new APIResponseDto<>(true, CategoryMessage.UPDATED_SUCCESS.getMessage(), updated);
    }

    @Override
    public APIResponseDto<Void> deleteCategory(Long categoryId) {
        Category existing = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException(CategoryMessage.NOT_FOUND.getMessage()));

        categoryRepository.delete(existing);
        return new APIResponseDto<>(true, CategoryMessage.DELETED_SUCCESS.getMessage(), null);
    }

    @Override
    public APIResponseDto<Category> getCategoryById(Long categoryId) {
        Category existing = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException(CategoryMessage.NOT_FOUND.getMessage()));
        return new APIResponseDto<>(true, CategoryMessage.FETCHED_SUCCESS.getMessage(), existing);
    }

    @Override
    public APIResponseDto<List<Category>> getAllCategories(Pageable pageable) {
        Page<Category> page = categoryRepository.findAll(pageable);
        return new APIResponseDto<>(true, CategoryMessage.FETCHED_SUCCESS.getMessage(), page.getContent());
    }
	
	@Override
	public APIResponseDto<List<Category>> getPopularCategories(Pageable pageable) {
		Page<Category> page = categoryRepository.findPopularCategories(pageable);
		return new APIResponseDto<>(true, CategoryMessage.FETCHED_SUCCESS.getMessage(), page.getContent());
	}
	
}
