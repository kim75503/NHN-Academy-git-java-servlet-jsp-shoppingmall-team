package com.nhnacademy.shoppingmall.category.domain;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;

@Getter
public class Category {

    @Positive(message = "카테고리 ID는 양수여야 합니다.")
    private final int categoryId;

    @NotBlank(message = "카테고리명은 필수입니다.")
    private final String categoryName;

    @Min(value = 0, message = "정렬 순서는 0 이상이어야 합니다.")
    private final int sortOrder;

    public Category(int categoryId, String categoryName, int sortOrder) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.sortOrder = sortOrder;
    }
}