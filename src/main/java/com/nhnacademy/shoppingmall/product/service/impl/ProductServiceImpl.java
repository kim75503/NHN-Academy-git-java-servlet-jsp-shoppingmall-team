package com.nhnacademy.shoppingmall.product.service.impl;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.repository.ProductRepository;
import com.nhnacademy.shoppingmall.product.service.ProductService;
import com.nhnacademy.shoppingmall.productcategory.repository.ProductCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {


    private final ProductRepository productRepository;
    private final ProductCategoryRepository productCategoryRepository;

    @Override
    @Transactional
    public void saveProduct(Product product, List<Integer> categoryIds) {
        validateCategoryIds(categoryIds);

        int productId = productRepository.saveAndGetId(product);

        for (Integer categoryId : categoryIds) {
            productCategoryRepository.save(productId, categoryId);
        }
    }

    @Override
    @Transactional
    public void updateProduct(Product product, List<Integer> categoryIds) {
        validateCategoryIds(categoryIds);

        productRepository.update(product);
        productCategoryRepository.deleteByProductId(product.getProductId());

        for (Integer categoryId : categoryIds) {
            productCategoryRepository.save(product.getProductId(), categoryId);
        }
    }

    @Override
    @Transactional
    public void deleteProduct(int productId) {
        productCategoryRepository.deleteByProductId(productId);
        productRepository.deleteById(productId);
    }

    @Override
    @Transactional(readOnly = true)
    public Product getProduct(int productId) {
        return productRepository.findById(productId).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> getProducts(int page, int size) {
        int offset = (page - 1) * size;
        return productRepository.findAll(offset, size);
    }

    @Override
    @Transactional(readOnly = true)
    public long getTotalCount() {
        return productRepository.totalCount();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Integer> getCategoryIdsByProductId(int productId) {
        return productCategoryRepository.findCategoryIdsByProductId(productId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Product> getProductPage(int page, int size) {
        int offset = (page - 1) * size;

        List<Product> products = productRepository.findAll(offset, size);
        long totalCount = productRepository.totalCount();

        return new Page<>(products, totalCount);
    }

    @Override
    @Transactional
    public void updateProductStock(int productId, int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("재고는 0개 미만이 될 수 없습니다.");
        }
        productRepository.updateProductStock(productId, stock);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> getProductsByIds(List<Integer> productIds) {
        return productRepository.getProductsByIds(productIds);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Product> getProductPage(int page, int size, List<Integer> categoryIds) {
        int offset = (page - 1) * size;

        List<Product> products;
        long totalCount;

        if (categoryIds == null || categoryIds.isEmpty()) {
            products = productRepository.findAll(offset, size);
            totalCount = productRepository.totalCount();
        } else {
            products = productRepository.findAllByCategoryIds(categoryIds, offset, size);
            totalCount = productRepository.totalCountByCategoryIds(categoryIds);
        }

        return new Page<>(products, totalCount);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Product> getProductPage(int page, int size, List<Integer> categoryIds, String keyword){
        int offset = (page - 1) * size;

        boolean hasCategory = categoryIds != null && !categoryIds.isEmpty();
        boolean hasKeyword = keyword != null && !keyword.trim().isEmpty();

        List<Product> products;
        long totalCount;

        if (!hasCategory && !hasKeyword) {
            products = productRepository.findAll(offset, size);
            totalCount = productRepository.totalCount();
        } else if (hasCategory && !hasKeyword) {
            products = productRepository.findAllByCategoryIds(categoryIds, offset, size);
            totalCount = productRepository.totalCountByCategoryIds(categoryIds);
        } else if (!hasCategory) {
            products = productRepository.findAllByKeyword(keyword, offset, size);
            totalCount = productRepository.totalCountByKeyword(keyword);
        } else {
            products = productRepository.findAllByCategoryIdsAndKeyword(categoryIds, keyword, offset, size);
            totalCount = productRepository.totalCountByCategoryIdsAndKeyword(categoryIds, keyword);
        }

        return new Page<>(products, totalCount);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> getTopProductsByCategoryId(int categoryId, int limit) {
        return productRepository.findTopByCategoryId(categoryId,limit);
    }

    private void validateCategoryIds(List<Integer> categoryIds) {
        if (categoryIds == null || categoryIds.isEmpty()) {
            throw new RuntimeException("상품은 최소 1개의 카테고리에 속해야 합니다.");
        }
        if (categoryIds.size() > 3) {
            throw new RuntimeException("상품은 최대 3개의 카테고리에만 속할 수 있습니다.");
        }
    }
}
