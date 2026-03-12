package com.nhnacademy.shoppingmall.productcategory.service;

import com.nhnacademy.shoppingmall.category.domain.Category;

import java.util.List;

public interface ProductCategoryService {
    void saveProductCategory(int productId, int categoryId);
    void deleteByProductId(int productId);
    List<Integer> getCategoryIdsByProductId(int productId);
    int getCountByProductId(int productId);

    List<Category> getCategoriesByProductId(int productId);
}