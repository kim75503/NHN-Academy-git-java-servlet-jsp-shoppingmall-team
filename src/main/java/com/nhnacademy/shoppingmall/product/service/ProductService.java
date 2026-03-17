package com.nhnacademy.shoppingmall.product.service;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.product.domain.Product;

import java.util.List;

public interface ProductService {
    void saveProduct(Product product, List<Integer> categoryIds);
    void updateProduct(Product product, List<Integer> categoryIds);
    void deleteProduct(int productId);
    Product getProduct(int productId);
    List<Product> getProducts(int page, int size);
    long getTotalCount();
    List<Integer> getCategoryIdsByProductId(int productId);
    Page<Product> getProductPage(int page, int size);
    void updateProductStock(int productId, int stock);
    List<Product> getProductsByIds(List<Integer> productIds);
    Page<Product> getProductPage(int page, int size, List<Integer> categoryIds);
    Page<Product> getProductPage(int page, int size, List<Integer> categoryIds, String keyword);

    List<Product> getTopProductsByCategoryId(int categoryId, int limit);
}