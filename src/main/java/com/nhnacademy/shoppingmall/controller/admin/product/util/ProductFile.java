package com.nhnacademy.shoppingmall.controller.admin.product.util;

import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class ProductFile {
    public static String saveFile(Part part, String uploadDir) throws IOException {
        if (part == null || part.getSize() == 0) {
            return null;
        }

        String submittedFileName = part.getSubmittedFileName();
        if (submittedFileName == null || submittedFileName.isBlank()) {
            return null;
        }

        int dotIndex = submittedFileName.lastIndexOf(".");
        String ext = (dotIndex == -1) ? "" : submittedFileName.substring(dotIndex).toLowerCase();

        String savedFileName = UUID.randomUUID().toString().replace("-", "") + ext;

        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        part.write(uploadDir + File.separator + savedFileName);
        return savedFileName;
    }
}