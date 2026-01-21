package com.beetech.store.service.category;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.beetech.store.model.Category;
import com.beetech.store.exceptions.AlreadyExistsException;
import com.beetech.store.exceptions.ResourceNotFoundException;
import com.beetech.store.repository.CategoryRepository;
import com.beetech.store.request.category.CategoryUpdateRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService {
    private final CategoryRepository categoryRepository;
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                                .orElseThrow(()-> new ResourceNotFoundException("Category not found"));

    }

    @Override
    public Category getCategoryByName(String name) {
        return categoryRepository.findByName(name);
    }

    @Override
    public List<Category> getAllCategories() {
       return categoryRepository.findAll();
    }

    @Override
    public Category addCategory(Category category) {
        return Optional.of(category).filter( c -> !categoryRepository.existsByName(c.getName()))
                .map(categoryRepository::save).orElseThrow(() -> new AlreadyExistsException("Category already exists"));
    }

    @Override
    public Category updateCategory(CategoryUpdateRequest request, Long categoryId) {
        return Optional.ofNullable(getCategoryById(categoryId)).map(oldCategory -> {
            oldCategory.setName(request.getName());
            return categoryRepository.save(oldCategory);
        }).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
    }

    @Override
    public void deleteCategory(Long id) {
       categoryRepository.findById(id)
                .ifPresentOrElse(categoryRepository::delete, ()-> new ResourceNotFoundException("Product not found"));
    }

}
