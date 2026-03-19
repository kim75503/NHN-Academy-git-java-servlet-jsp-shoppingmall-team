package com.nhnacademy.shoppingmall.productcategory.domain;

import jakarta.validation.constraints.Positive;
import lombok.Getter;

@Getter
public class ProductCategory {

    @Positive(message = "PC ID는 양수여야 합니다.")
    private final int pcId;

    @Positive(message = "상품 ID는 양수여야 합니다.")
    private final int productId;

    @Positive(message = "카테고리 ID는 양수여야 합니다.")
    private final int categoryId;

    public ProductCategory(int pcId, int productId, int categoryId) {
        this.pcId = pcId;
        this.productId = productId;
        this.categoryId = categoryId;
    }
}