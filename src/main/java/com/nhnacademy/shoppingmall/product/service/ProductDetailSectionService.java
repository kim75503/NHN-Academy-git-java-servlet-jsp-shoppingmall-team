package com.nhnacademy.shoppingmall.product.service;

import com.nhnacademy.shoppingmall.product.domain.ProductDetailSection;

import java.util.List;

public interface ProductDetailSectionService {
    void saveSections(List<ProductDetailSection> sections);
    List<ProductDetailSection> getSectionsByProductId(int productId);
    void replaceSections(int productId, List<ProductDetailSection> sections);
}
