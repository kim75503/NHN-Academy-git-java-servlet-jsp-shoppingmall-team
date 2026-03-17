package com.nhnacademy.shoppingmall.product.repository;

import com.nhnacademy.shoppingmall.product.domain.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    int save(Product product);
    int update(Product product);
    int deleteById(int productId);
    Optional<Product> findById(int productId);
    List<Product> findAll(int offset, int size);
    long totalCount();
    int saveAndGetId(Product product);
    void updateProductStock(int productId, int stock);
    List<Product> getProductsByIds(List<Integer> productIds);
}