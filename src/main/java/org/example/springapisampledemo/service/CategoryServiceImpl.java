package org.example.springapisampledemo.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.springapisampledemo.dto.*;
import org.example.springapisampledemo.entity.Category;
import org.example.springapisampledemo.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl implements CategoryService{
    private final CategoryRepository categoryRepository;
    private Integer nextId = 1100;

    private CategoryResponse mapToResponse(Category category){
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getDescription(),
                category.getIsActive()
        );
    }

    private Category mapToEntity(CategoryRequest request){
        Category category = new Category();
        category.setName(request.name());
        category.setDescription(request.description());
        category.setIsActive(request.isActive());
        return category;
    }


    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        var category = mapToEntity(request);
        category.setId(nextId++);
        return mapToResponse(categoryRepository.createCategory(category));
    }

    @Override
    public List<CategoryResponse> findAllCategory() {
        return categoryRepository.getAllCategory().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CategoryResponse updateCategory(Integer id, UpdateCategoryRequest request) {
        var existingCategory = categoryRepository.findCategoryById(id);
        if (existingCategory == null){
            log.info("category with id {} not found", id);
            return null;
        }

        if(request.name()!=null)
            existingCategory.setName(request.name());
        if(request.description()!=null)
            existingCategory.setDescription(request.description());
        if(request.isActive()!=null)
            existingCategory.setIsActive(request.isActive());
        // update product
        categoryRepository.updateCategory(existingCategory);
        return mapToResponse(existingCategory);
    }

    @Override
    public CategoryResponse findCategoryById(Integer id) {
        var category = categoryRepository.findCategoryById(id);
        if (category == null){
            log.info(" Category with id {} not found", id);
            return null;
        }
        return mapToResponse(category);
    }

    @Override
    public Boolean deleteCategory(Integer id) {
        var product = categoryRepository.findCategoryById(id);
        if (product == null){
            log.info("Category with id {} not found", id);
            return null;
        }
        categoryRepository.deleteCategory(id);
        return true;
    }
}
