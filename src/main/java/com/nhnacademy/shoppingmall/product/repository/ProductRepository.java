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

    List<Product> findAllByCategoryIds(List<Integer> categoryIds, int offset, int size);
    long totalCountByCategoryIds(List<Integer> categoryIds);

    List<Product> findAllByKeyword(String keyword, int offset, int size);
    long totalCountByKeyword(String keyword);

    List<Product> findAllByCategoryIdsAndKeyword(List<Integer> categoryIds, String keyword, int offset, int size);
    long totalCountByCategoryIdsAndKeyword(List<Integer> categoryIds, String keyword);

    int saveAndGetId(Product product);
    void updateProductStock(int productId, int stock);
    List<Product> getProductsByIds(List<Integer> productIds);

    List<Product> findTopByCategoryId(int categoryId, int limit);
}