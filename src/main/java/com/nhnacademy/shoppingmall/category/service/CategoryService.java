package com.nhnacademy.shoppingmall.category.service;

import com.nhnacademy.shoppingmall.category.domain.Category;

import java.util.List;

public interface CategoryService {
    void saveCategory(Category category);
    void updateCategory(Category category);
    void deleteCategory(int categoryId);
    Category getCategory(int categoryId);
    List<Category> getCategories();
}
