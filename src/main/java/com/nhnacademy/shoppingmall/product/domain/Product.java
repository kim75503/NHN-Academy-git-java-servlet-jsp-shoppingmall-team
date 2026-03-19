package com.nhnacademy.shoppingmall.product.domain;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;

@Getter
public class Product {

    @Positive(message = "상품 ID는 양수여야 합니다.")
    private final int productId;

    @NotBlank(message = "상품명은 필수입니다.")
    private final String productName;

    @Min(value = 0, message = "상품 가격은 0 이상이어야 합니다.")
    private final int productPrice;

    @Min(value = 0, message = "재고는 0 이상이어야 합니다.")
    private final int productStock;

    private final String thumbImage;
    private final String thumbImageType;
    private final String detailImage;
    private final String detailImageType;

    public Product(int productId, String productName, int productPrice, int productStock,
                   String thumbImage, String thumbImageType, String detailImage, String detailImageType) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productStock = productStock;
        this.thumbImage = thumbImage;
        this.thumbImageType = thumbImageType;
        this.detailImage = detailImage;
        this.detailImageType =detailImageType;
    }
}