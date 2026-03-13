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


    public Product(int productId, String productName, int productPrice, int productStock,
                   String thumbImage, String detailImage) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productStock = productStock;
        this.thumbImage = thumbImage;
        this.detailImage = detailImage;
    }

}
