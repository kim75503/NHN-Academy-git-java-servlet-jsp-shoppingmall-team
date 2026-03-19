package com.nhnacademy.shoppingmall.controller.admin.product.util;

import lombok.*;


@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ImageData {
    private String mimeType;
    private String base64Data;
}