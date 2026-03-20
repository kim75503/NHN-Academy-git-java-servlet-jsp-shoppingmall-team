package com.nhnacademy.shoppingmall.productcategory.service.impl;
import com.nhnacademy.shoppingmall.category.domain.Category;
import com.nhnacademy.shoppingmall.productcategory.repository.ProductCategoryRepository;
import com.nhnacademy.shoppingmall.productcategory.service.ProductCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductCategoryServiceImpl implements ProductCategoryService {

    private final ProductCategoryRepository productCategoryRepository;


    @Override
    @Transactional
    public void saveProductCategory(int productId, int categoryId) {
        int result = productCategoryRepository.save(productId, categoryId);
        if (result != 1) {
            throw new RuntimeException("상품-카테고리 연결 저장 실패");
        }
    }

    @Override
    @Transactional
    public void deleteByProductId(int productId) {
        productCategoryRepository.deleteByProductId(productId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Integer> getCategoryIdsByProductId(int productId) {
        return productCategoryRepository.findCategoryIdsByProductId(productId);
    }

    @Override
    @Transactional(readOnly = true)
    public int getCountByProductId(int productId) {
        return productCategoryRepository.countByProductId(productId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> getCategoriesByProductId(int productId) {
        return productCategoryRepository.findCategoriesByProductId(productId);
    }
}
