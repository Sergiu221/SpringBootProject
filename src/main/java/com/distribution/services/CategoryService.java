package com.distribution.services;

import com.distribution.dtos.CategoryDTO;
import com.distribution.entities.Category;

import java.util.List;

public interface CategoryService {

    List<Category> getAllCategoriesWithCandidates();

    List<CategoryDTO> getAllCategories();

    void add(CategoryDTO categoryDTO);

    CategoryDTO updateCategory(Integer id, CategoryDTO categoryDTO);

    void deleteCategory(Integer cnp);
}
