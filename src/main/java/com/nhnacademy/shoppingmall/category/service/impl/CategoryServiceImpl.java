package com.nhnacademy.shoppingmall.category.service.impl;

import com.nhnacademy.shoppingmall.category.domain.Category;
import com.nhnacademy.shoppingmall.category.repository.CategoryRepository;
import com.nhnacademy.shoppingmall.category.service.CategoryService;
import com.nhnacademy.shoppingmall.common.page.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    @Transactional
    public void saveCategory(Category category) {
        categoryRepository.save(category);
    }

    @Override
    @Transactional
    public void updateCategory(Category category) {
        categoryRepository.update(category);
    }

    @Override
    @Transactional
    public void deleteCategory(int categoryId) {
        categoryRepository.deleteById(categoryId);
    }

    @Override
    @Transactional(readOnly = true)
    public Category getCategory(int categoryId) {
        return categoryRepository.findById(categoryId).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> getCategories() {
        return categoryRepository.findAllOrderBySortOrderAsc();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Category> getCategoryPage(int page, int size) {
        int offset = (page - 1) * size;
        List<Category> categories = categoryRepository.findAllOrderBySortOrderAsc(offset, size);
        long totalCount = categoryRepository.totalCount();

        return new Page<>(categories, totalCount);
    }

    @Override
    @Transactional(readOnly = true)
    public Category getTopPriorityCategoryByKeyword(String keyword) {
        return categoryRepository.findTopPriorityCategoryByKeyword(keyword);
    }


}



