package com.triplea.InventoryManagementSystem.service;

import java.util.Optional;

import com.triplea.InventoryManagementSystem.dto.CategoryDTO;
import com.triplea.InventoryManagementSystem.dto.Response;

public interface CategoryService {
    Response createCategory(CategoryDTO categoryDTO);
    Response getAllCategories();
    Response getCategoryById(Long id);
    Response updateCategory(Long id, CategoryDTO categoryDTO);
    Response deleteCategory(Long id);

    Optional<Long> getCategoryIdByName(String categoryName);
    Long createCategoryIfNotExists(String name);
}
