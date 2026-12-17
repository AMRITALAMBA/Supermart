package com.supermart.service;



import com.supermart.dto.CategoryRequest;
import com.supermart.dto.CategoryResponse;

import java.util.List;

public interface CategoryService {

    CategoryResponse createCategory(CategoryRequest request);

    List<CategoryResponse> getAllCategories();

    CategoryResponse getCategoryById(Long id);

    CategoryResponse updateCategory(Long id, CategoryRequest request);

    CategoryResponse getCategoryByName(String name);

    void deleteCategory(Long id);

}
