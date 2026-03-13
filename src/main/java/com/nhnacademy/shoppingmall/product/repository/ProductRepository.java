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

    List<Product> findAllByCategoryId(int categoryId, int offset, int size);
    long totalCountByCategoryId(int categoryId);

    int saveAndGetId(Product product);
}