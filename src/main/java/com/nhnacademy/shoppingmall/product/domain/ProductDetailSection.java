package com.nhnacademy.shoppingmall.product.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDetailSection {
    private final int detailId;
    private final int productId;
    private final int sectionOrder;
    private final String sectionName;
    private final String description;
    private final String descriptionImage;
    private final String descriptionImageType;

    public ProductDetailSection(int detailId, int productId, int sectionOrder,
                                String sectionName, String description, String descriptionImage,
                                String descriptionImageType) {
        this.detailId = detailId;
        this.productId = productId;
        this.sectionOrder = sectionOrder;
        this.sectionName = sectionName;
        this.description = description;
        this.descriptionImage = descriptionImage;
        this.descriptionImageType = descriptionImageType;
    }
}
