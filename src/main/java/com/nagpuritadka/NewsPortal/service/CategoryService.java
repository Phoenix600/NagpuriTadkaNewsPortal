package com.nagpuritadka.NewsPortal.service;

import com.nagpuritadka.NewsPortal.dto.APIResponseDto;
import com.nagpuritadka.NewsPortal.model.Category;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CategoryService {

    // Create
    APIResponseDto<Category> createCategory(Category category);

    // Update
    APIResponseDto<Category> updateCategory(Long categoryId, Category category);

    // Delete
    APIResponseDto<Void> deleteCategory(Long categoryId);

    // Get by ID
    APIResponseDto<Category> getCategoryById(Long categoryId);

    // Get all with pagination
    APIResponseDto<List<Category>> getAllCategories(Pageable pageable);

    // Get popular categories (custom query)
    APIResponseDto<List<Category>> getPopularCategories(Pageable pageable);
}
