package com.nagpuritadka.NewsPortal.controller;

import com.nagpuritadka.NewsPortal.dto.APIResponseDto;
import com.nagpuritadka.NewsPortal.model.Category;
import com.nagpuritadka.NewsPortal.service.CategoryService;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    // Create category
    @PostMapping
    public APIResponseDto<Category> createCategory(@RequestBody Category category) {
        return categoryService.createCategory(category);
    }

    // Update category
    @PutMapping("/{id}")
    public APIResponseDto<Category> updateCategory(@PathVariable Long id, @RequestBody Category category) {
        return categoryService.updateCategory(id, category);
    }

    // Delete category
    @DeleteMapping("/{id}")
    public APIResponseDto<Void> deleteCategory(@PathVariable Long id) {
        return categoryService.deleteCategory(id);
    }

    // Get category by ID
    @GetMapping("/{id}")
    public APIResponseDto<Category> getCategoryById(@PathVariable Long id) {
        return categoryService.getCategoryById(id);
    }

    // Get all categories with pagination
    @GetMapping
    public APIResponseDto<List<Category>> getAllCategories(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return categoryService.getAllCategories(pageable);
    }

    // Get popular categories with pagination
    @GetMapping("/popular")
    public APIResponseDto<List<Category>> getPopularCategories(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return categoryService.getPopularCategories(pageable);
    }
}
