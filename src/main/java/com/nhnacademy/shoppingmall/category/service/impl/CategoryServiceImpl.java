package com.nhnacademy.shoppingmall.category.service.impl;

import com.nhnacademy.shoppingmall.category.domain.Category;
import com.nhnacademy.shoppingmall.category.repository.CategoryRepository;
import com.nhnacademy.shoppingmall.category.service.CategoryService;
import com.nhnacademy.shoppingmall.common.page.Page;

import java.util.List;

public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void saveCategory(Category category) {
        categoryRepository.save(category);
    }

    @Override
    public void updateCategory(Category category) {
        categoryRepository.update(category);
    }

    @Override
    public void deleteCategory(int categoryId) {
        categoryRepository.deleteById(categoryId);
    }

    @Override
    public Category getCategory(int categoryId) {
        return categoryRepository.findById(categoryId).orElse(null);
    }

    @Override
    public List<Category> getCategories() {
        return categoryRepository.findAllOrderBySortOrderAsc();
    }

    @Override
    public Page<Category> getCategoryPage(int page, int size) {
        int offset = (page - 1) * size;
        List<Category> categories = categoryRepository.findAllOrderBySortOrderAsc(offset, size);
        long totalCount = categoryRepository.totalCount();

        return new Page<>(categories, totalCount);
    }

    @Override
    public Category getTopPriorityCategoryByKeyword(String keyword) {
        return categoryRepository.findTopPriorityCategoryByKeyword(keyword);
    }


}



