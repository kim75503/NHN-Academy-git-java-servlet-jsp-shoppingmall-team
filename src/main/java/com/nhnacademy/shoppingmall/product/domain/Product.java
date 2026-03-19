package com.nhnacademy.shoppingmall.product.domain;

import jakarta.servlet.http.Part;
import lombok.Getter;

@Getter
public class Product {
    private final int productId;
    private final String productName;
    private final int productPrice;
    private final int productStock;
    private final String thumbImage;
    private final String detailImage;
    private final String thumbImageType;
    private final String detailImageType;

    public Product(int productId, String productName, int productPrice, int productStock,
                   String thumbImage, String detailImage, String thumbImageType, String detailImageType) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productStock = productStock;
        this.thumbImage = thumbImage;
        this.detailImage = detailImage;
        this.thumbImageType = thumbImageType;
        this.detailImageType =detailImageType;
    }

}
