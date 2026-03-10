package com.nhnacademy.shoppingmall.productcategory.domain;


import lombok.Getter;

@Getter
public class ProductCategory {
    private final int pcId;
    private final int productId;
    private final int categoryId;

    public ProductCategory(int pcId, int productId, int categoryId) {
        this.pcId = pcId;
        this.productId = productId;
        this.categoryId = categoryId;
    }

}
