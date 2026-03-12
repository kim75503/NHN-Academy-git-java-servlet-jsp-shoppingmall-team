package com.nhnacademy.shoppingmall.productcategory.repository;

import com.nhnacademy.shoppingmall.category.domain.Category;

import java.util.List;

public interface ProductCategoryRepository {
    int save(int productId, int categoryId);
    int deleteByProductId(int productId);
    List<Integer> findCategoryIdsByProductId(int productId);
    int countByProductId(int productId);

    List<Category> findCategoriesByProductId(int productId);

}
