package org.example.springapisampledemo.service;


import org.example.springapisampledemo.dto.CategoryRequest;
import org.example.springapisampledemo.dto.CategoryResponse;
import org.example.springapisampledemo.dto.UpdateCategoryRequest;

import java.util.List;

public interface CategoryService {
    CategoryResponse createCategory(CategoryRequest request);
    List<CategoryResponse> findAllCategory();
    CategoryResponse updateCategory(Integer id, UpdateCategoryRequest categoryRequest);
    CategoryResponse findCategoryById(Integer id);
    Boolean deleteCategory(Integer id);
}
