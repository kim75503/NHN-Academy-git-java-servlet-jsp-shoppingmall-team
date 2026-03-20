package com.nhnacademy.shoppingmall.controller.admin.product.section;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@AllArgsConstructor
public class SectionForm {
    private final int sectionOrder;
    private final String sectionName;
    private final String description;
    private final MultipartFile descriptionImageFile;
    private final String existingDescriptionImage;
    private final String existingDescriptionImageType;
}