package com.nhnacademy.shoppingmall.category.domain;

import lombok.Getter;

@Getter
public class Category {
    private final int categoryId;
    private final String categoryName;
    private final int sortOrder;

    public Category(int categoryId, String categoryName, int sortOrder) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.sortOrder = sortOrder;
    }

}
