// CategoryService.java
package com.sboot.service;
 
import com.sboot.dto.CategoryRequest;
import com.sboot.dto.CategoryResponse;
import com.sboot.entity.Category;
import com.sboot.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
 
@Service
public class CategoryService {
 
    @Autowired private CategoryRepository categoryRepository;
 
    public Category createCategory(CategoryRequest request) {
        Category category = new Category();
        category.setCategoryName(request.getCategoryName());
        return categoryRepository.save(category);
    }
 
    public Category updateCategory(Long id, CategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        category.setCategoryName(request.getCategoryName());
        return categoryRepository.save(category);
    }
 
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
 
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }
 
    private CategoryResponse toDTO(Category category) {
        CategoryResponse dto = new CategoryResponse();
        dto.setCategoriesId(category.getCategoriesId());
        dto.setCategoryName(category.getCategoryName());
        return dto;
    }
}
 
 