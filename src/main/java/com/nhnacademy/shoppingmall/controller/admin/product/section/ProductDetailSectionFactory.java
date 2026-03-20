package com.nhnacademy.shoppingmall.controller.admin.product.section;

import com.nhnacademy.shoppingmall.controller.admin.product.util.ImageData;
import com.nhnacademy.shoppingmall.controller.admin.product.util.ProductFile;
import com.nhnacademy.shoppingmall.product.domain.ProductDetailSection;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductDetailSectionFactory {

    public List<ProductDetailSection> buildSections(int productId, List<SectionForm> sectionForms) throws Exception {
        List<ProductDetailSection> sections = new ArrayList<>();

        for (SectionForm form : sectionForms) {
            addSectionIfPresent(sections, productId, form);
        }

        return sections;
    }

    private void addSectionIfPresent(List<ProductDetailSection> sections,
                                     int productId,
                                     SectionForm form) throws Exception {

        ImageData newImageData = ProductFile.toBase64ImageData(form.getDescriptionImageFile());

        String image = newImageData != null
                ? newImageData.getBase64Data()
                : form.getExistingDescriptionImage();

        String imageType = newImageData != null
                ? newImageData.getMimeType()
                : form.getExistingDescriptionImageType();

        boolean hasName = form.getSectionName() != null && !form.getSectionName().isBlank();
        boolean hasDescription = form.getDescription() != null && !form.getDescription().isBlank();
        boolean hasImage = image != null && !image.isBlank();

        if (!hasName && !hasDescription && !hasImage) {
            return;
        }

        String sectionName = hasName ? form.getSectionName() : "상세 섹션 " + form.getSectionOrder();

        sections.add(new ProductDetailSection(
                0,
                productId,
                form.getSectionOrder(),
                sectionName,
                form.getDescription(),
                image,
                imageType
        ));
    }
}
