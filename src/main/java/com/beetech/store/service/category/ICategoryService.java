package com.beetech.store.service.category;

import java.util.List;

import com.beetech.store.model.Category;

import com.beetech.store.request.category.CategoryUpdateRequest;

public interface ICategoryService {
    Category getCategoryById (Long id);
    Category getCategoryByName(String name);
    List<Category> getAllCategories();
    Category addCategory(Category name);
    Category updateCategory(CategoryUpdateRequest category, Long categoryId);
    void deleteCategory(Long id);
}
