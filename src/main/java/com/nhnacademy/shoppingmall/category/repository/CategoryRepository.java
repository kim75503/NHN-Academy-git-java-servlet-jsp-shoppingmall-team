package com.nhnacademy.shoppingmall.category.repository;

import com.nhnacademy.shoppingmall.category.domain.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository {
    int save(Category category);
    int update(Category category);
    int deleteById(int categoryId);
    Optional<Category> findById(int categoryId);
    List<Category> findAllOrderBySortOrderAsc();
    List<Category> findAllOrderBySortOrderAsc(int offset, int size);
    long totalCount();

    Category findTopPriorityCategoryByKeyword(String keyword);
}
