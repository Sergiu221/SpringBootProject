package com.distribution.services;

import com.distribution.dtos.CategoryDto;
import com.distribution.entities.Category;

import java.util.List;

public interface CategoryService {

    List<Category> getAllCategoriesWithCandidates();

    List<CategoryDto> getAllCategories();

    void add(CategoryDto categoryDTO);

    CategoryDto updateCategory(Integer id, CategoryDto categoryDTO);

    void deleteCategory(Integer cnp);
}
