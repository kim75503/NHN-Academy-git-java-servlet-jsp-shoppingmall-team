package com.nhnacademy.shoppingmall.controller.admin.product;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.controller.admin.product.util.ProductFile;
import com.nhnacademy.shoppingmall.product.domain.Product;

import com.nhnacademy.shoppingmall.product.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.product.service.ProductService;
import com.nhnacademy.shoppingmall.product.service.impl.ProductServiceImpl;

import com.nhnacademy.shoppingmall.productcategory.repository.impl.ProductCategoryRepositoryImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.util.ArrayList;
import java.util.List;

@RequestMapping(method = RequestMapping.Method.POST, value = "/admin/product/updateAction.do")
public class AdminProductUpdatePostController implements BaseController {

    private final ProductService productService =
            new ProductServiceImpl(new ProductRepositoryImpl(), new ProductCategoryRepositoryImpl());

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        try {
            int productId = Integer.parseInt(req.getParameter("productId"));
            String productName = req.getParameter("productName");
            int productPrice = Integer.parseInt(req.getParameter("productPrice"));
            int productStock = Integer.parseInt(req.getParameter("productStock"));

            String existingThumbImage = req.getParameter("existingThumbImage");
            String existingDetailImage = req.getParameter("existingDetailImage");

            Part thumbPart = req.getPart("thumbImageFile");
            Part detailPart = req.getPart("detailImageFile");

            String uploadDir = req.getServletContext().getRealPath("/resources/uploads");

            String thumbImage = ProductFile.saveFile(thumbPart, uploadDir);
            String detailImage = ProductFile.saveFile(detailPart, uploadDir);

            if (thumbImage == null) {
                thumbImage = existingThumbImage;
            }
            if (detailImage == null) {
                detailImage = existingDetailImage;
            }

            String[] categoryValues = req.getParameterValues("categoryIds");
            List<Integer> categoryIds = new ArrayList<>();
            if (categoryValues != null) {
                for (String value : categoryValues) {
                    categoryIds.add(Integer.parseInt(value));
                }
            }

            Product product = new Product(
                    productId,
                    productName,
                    productPrice,
                    productStock,
                    thumbImage,
                    detailImage
            );

            productService.updateProduct(product, categoryIds);

            return "redirect:/admin/product/list.do";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}