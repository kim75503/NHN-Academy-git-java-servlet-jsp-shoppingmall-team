package com.nhnacademy.shoppingmall.product.repository;

import com.nhnacademy.shoppingmall.product.domain.ProductDetailSection;

import java.util.List;

public interface ProductDetailSectionRepository {
    int save(ProductDetailSection productDetailSection);
    List<ProductDetailSection> findByProductId(int productId);
    int deleteByProductId(int productId);
}
