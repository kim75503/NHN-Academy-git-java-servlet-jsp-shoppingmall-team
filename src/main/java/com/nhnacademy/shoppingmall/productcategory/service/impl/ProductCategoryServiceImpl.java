package com.nhnacademy.shoppingmall.productcategory.service.impl;
import com.nhnacademy.shoppingmall.category.domain.Category;
import com.nhnacademy.shoppingmall.productcategory.repository.ProductCategoryRepository;
import com.nhnacademy.shoppingmall.productcategory.service.ProductCategoryService;

import java.util.List;

public class ProductCategoryServiceImpl implements ProductCategoryService {

    private final ProductCategoryRepository productCategoryRepository;

    public ProductCategoryServiceImpl(ProductCategoryRepository productCategoryRepository) {
        this.productCategoryRepository = productCategoryRepository;
    }

    @Override
    public void saveProductCategory(int productId, int categoryId) {
        int result = productCategoryRepository.save(productId, categoryId);
        if (result != 1) {
            throw new RuntimeException("상품-카테고리 연결 저장 실패");
        }
    }

    @Override
    public void deleteByProductId(int productId) {
        productCategoryRepository.deleteByProductId(productId);
    }

    @Override
    public List<Integer> getCategoryIdsByProductId(int productId) {
        return productCategoryRepository.findCategoryIdsByProductId(productId);
    }

    @Override
    public int getCountByProductId(int productId) {
        return productCategoryRepository.countByProductId(productId);
    }

    @Override
    public List<Category> getCategoriesByProductId(int productId) {
        return productCategoryRepository.findCategoriesByProductId(productId);
    }
}
