package com.nhnacademy.shoppingmall.controller.admin.product;

import com.nhnacademy.shoppingmall.category.service.CategoryService;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.controller.admin.product.util.ProductFile;
import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.service.ProductService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/product")
public class AdminProductController {

    private final ProductService productService;
    private final CategoryService categoryService;

    @PostMapping("/deleteAction.do")
    public String deleteAction(@RequestParam("productId")int productId) {
        productService.deleteProduct(productId);
        return "redirect:/admin/product/list.do";
    }

    @GetMapping("/list.do")
    public String list(Model model, @RequestParam("page") String pageParam) {
        int page = 1;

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

        model.addAttribute("productPage", productPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);

        return "/admin/product/product_list";
    }

    @GetMapping("/register.do")
    public String register(Model model) {
        model.addAttribute("categories", categoryService.getCategories());
        return "/admin/product/product_register";
    }

    @PostMapping("/admin/product/registerAction.do")
    public String registerAction(HttpSession session,
                                 @RequestParam("productName")String productName,
                                 @RequestParam("productPrice")int productPrice,
                                 @RequestParam("productStock")int productStock,
                                 @RequestParam(value = "categoryIds", required = false) List<Integer> categoryIds,
                                 @RequestParam("thumbImageFile")Part thumbImageFile,
                                 @RequestParam("detailImageFile")Part detailImageFile) {
        try {
            String uploadDir = session.getServletContext().getRealPath("resources/uploads");

            String thumbImage = ProductFile.saveFile(thumbImageFile, uploadDir);
            String detailImage = ProductFile.saveFile(detailImageFile, uploadDir);

            if (categoryIds == null) {
                categoryIds = new ArrayList<>();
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
    public String update(Model model, @RequestParam("productId")int productId) {
        model.addAttribute("product", productService.getProduct(productId));
        model.addAttribute("categories", categoryService.getCategories());
        model.addAttribute("selectedCategoryIds", productService.getCategoryIdsByProductId(productId));

        return "/admin/product/product_update";
    }

    @PostMapping("/updateAction.do")
    public String updateAction(HttpSession session,
                               @RequestParam("productId")int productId,
                               @RequestParam("productName")String productName,
                               @RequestParam("productPrice")int productPrice,
                               @RequestParam("productStock")int productStock,
                               @RequestParam("existingThumbImage")String existingThumbImage,
                               @RequestParam("existingDetailImage")String existingDetailImage,
                               @RequestParam("thumbImageFile")Part thumbPart,
                               @RequestParam("detailImageFile")Part detailPart,
                               @RequestParam(value = "categoryIds", required = false) List<Integer> categoryIds) {
        try {
            String uploadDir = session.getServletContext().getRealPath("/resources/uploads");

            String thumbImage = ProductFile.saveFile(thumbPart, uploadDir);
            String detailImage = ProductFile.saveFile(detailPart, uploadDir);

            if (thumbImage == null) {
                thumbImage = existingThumbImage;
            }
            if (detailImage == null) {
                detailImage = existingDetailImage;
            }


            if (categoryIds == null) {
                categoryIds = new ArrayList<>();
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