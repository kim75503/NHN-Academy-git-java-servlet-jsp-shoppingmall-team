package com.nhnacademy.shoppingmall.productcategory.service;

import java.util.List;

public interface ProductCategoryService {
    void saveProductCategory(int productId, int categoryId);
    void deleteByProductId(int productId);
    List<Integer> getCategoryIdsByProductId(int productId);
    int getCountByProductId(int productId);
}