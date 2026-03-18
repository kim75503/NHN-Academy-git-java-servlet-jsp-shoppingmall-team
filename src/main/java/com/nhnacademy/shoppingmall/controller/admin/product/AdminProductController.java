package com.nhnacademy.shoppingmall.controller.admin.product;

import com.nhnacademy.shoppingmall.category.service.CategoryService;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.controller.admin.product.util.ProductFile;
import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.service.ProductService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/product")
public class AdminProductController {

    private final ProductService productService;
    private final CategoryService categoryService;

    @PostMapping("/deleteAction.do")
    public String deleteAction(HttpServletRequest req, HttpServletResponse resp) {
        int productId = Integer.parseInt(req.getParameter("productId"));
        productService.deleteProduct(productId);
        return "redirect:/admin/product/list.do";
    }

    @GetMapping("/list.do")
    public String list(HttpServletRequest req, HttpServletResponse resp) {
        int page = 1;
        String pageParam = req.getParameter("page");

        if (pageParam != null && !pageParam.isBlank()) {
            page = Integer.parseInt(pageParam);
        }

        int size = 10;

        Page<Product> productPage = productService.getProductPage(page, size);

        long totalCount = productPage.getTotalCount();
        int totalPage = (int) Math.ceil((double) totalCount / size);

        if (totalPage == 0) {
            totalPage = 1;
        }

        req.setAttribute("productPage", productPage);
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPage", totalPage);

        return "/admin/product/product_list";
    }

    @GetMapping("/register.do")
    public String register(HttpServletRequest req, HttpServletResponse resp) {
        req.setAttribute("categories", categoryService.getCategories());
        return "/admin/product/product_register";
    }

    @PostMapping("/admin/product/registerAction.do")
    public String registerAction(HttpServletRequest req, HttpServletResponse resp) {
        try {
            String productName = req.getParameter("productName");
            int productPrice = Integer.parseInt(req.getParameter("productPrice"));
            int productStock = Integer.parseInt(req.getParameter("productStock"));

            Part thumbPart = req.getPart("thumbImageFile");
            Part detailPart = req.getPart("detailImageFile");

            String uploadDir = req.getServletContext().getRealPath("resources/uploads");

            String thumbImage = ProductFile.saveFile(thumbPart, uploadDir);
            String detailImage = ProductFile.saveFile(detailPart, uploadDir);

            String[] categoryValues = req.getParameterValues("categoryIds");
            List<Integer> categoryIds = new ArrayList<>();
            if (categoryValues != null) {
                for (String value : categoryValues) {
                    categoryIds.add(Integer.parseInt(value));
                }
            }

            Product product = new Product(
                    0,
                    productName,
                    productPrice,
                    productStock,
                    thumbImage,
                    detailImage
            );

            productService.saveProduct(product, categoryIds);

            return "redirect:/admin/product/list.do";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/update.do")
    public String update(HttpServletRequest req, HttpServletResponse resp) {
        int productId = Integer.parseInt(req.getParameter("productId"));

        req.setAttribute("product", productService.getProduct(productId));
        req.setAttribute("categories", categoryService.getCategories());
        req.setAttribute("selectedCategoryIds", productService.getCategoryIdsByProductId(productId));

        return "/admin/product/product_update";
    }

    @PostMapping("/updateAction.do")
    public String updateAction(HttpServletRequest req, HttpServletResponse resp) {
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