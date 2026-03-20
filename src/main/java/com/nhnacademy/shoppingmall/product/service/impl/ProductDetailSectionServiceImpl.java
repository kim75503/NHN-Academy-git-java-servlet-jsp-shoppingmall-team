package com.nhnacademy.shoppingmall.product.service.impl;

import com.nhnacademy.shoppingmall.product.domain.ProductDetailSection;
import com.nhnacademy.shoppingmall.product.repository.ProductDetailSectionRepository;
import com.nhnacademy.shoppingmall.product.service.ProductDetailSectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ProductDetailSectionServiceImpl implements ProductDetailSectionService {

    private final ProductDetailSectionRepository repository;

    @Override
    public void saveSections(List<ProductDetailSection> sections) {
        for (ProductDetailSection section : sections){
            repository.save(section);
        }
    }

    @Override
    public List<ProductDetailSection> getSectionsByProductId(int productId) {
        return repository.findByProductId(productId);
    }

    @Override
    public void replaceSections(int productId, List<ProductDetailSection> sections) {
        repository.deleteByProductId(productId);
        saveSections(sections);
    }
}
