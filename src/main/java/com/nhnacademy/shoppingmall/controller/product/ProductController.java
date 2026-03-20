package com.nhnacademy.shoppingmall.controller.product;

import com.nhnacademy.shoppingmall.category.domain.Category;
import com.nhnacademy.shoppingmall.category.service.CategoryService;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.domain.ProductDetailSection;
import com.nhnacademy.shoppingmall.product.service.ProductDetailSectionService;
import com.nhnacademy.shoppingmall.product.service.ProductService;
import com.nhnacademy.shoppingmall.productcategory.service.ProductCategoryService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final ProductCategoryService productCategoryService;
    private final ProductDetailSectionService productDetailSectionService;

    @GetMapping("/list.do")
    public String list(Model model,
                       @RequestParam(value = "page", required = false, defaultValue = "1") int page,
                       @RequestParam(value = "categoryId", required = false) List<Integer> categoryIds,
                       @RequestParam(value = "keyword", required = false) String keyword) {

        if (categoryIds == null) {
            categoryIds = new ArrayList<>();
        }

        if (keyword != null) {
            keyword = keyword.trim();
            if (keyword.isEmpty()) {
                keyword = null;
            }
        }

        int size = 9;

        Category recommendedCategory = null;
        List<Product> recommendedProducts = Collections.emptyList();

        if (keyword != null && !keyword.isBlank()) {
            recommendedCategory = categoryService.getTopPriorityCategoryByKeyword(keyword);

            if (recommendedCategory != null) {
                recommendedProducts =
                        productService.getTopProductsByCategoryId(recommendedCategory.getCategoryId(), 4);
            }
        }

        Page<Product> productPage = productService.getProductPage(page, size, categoryIds, keyword);

        int totalPage = (int) Math.ceil((double) productPage.getTotalCount() / size);
        if (totalPage == 0) {
            totalPage = 1;
        }

        List<String> selectedCategoryIds = categoryIds.stream()
                .map(String::valueOf)
                .toList();

        model.addAttribute("productPage", productPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);
        model.addAttribute("selectedCategoryId", categoryIds);
        model.addAttribute("categories", categoryService.getCategories());
        model.addAttribute("selectedCategoryIds", selectedCategoryIds);
        model.addAttribute("keyword", keyword);
        model.addAttribute("recommendedCategory", recommendedCategory);
        model.addAttribute("recommendedProducts", recommendedProducts);

        return "shop/product/product_list";
    }

    @GetMapping("/view.do")
    public String view(Model model,
                       HttpSession session,
                       @RequestParam(value = "productId", required = false) Integer productId,
                       @RequestParam(value = "categoryId", required = false) String[] selectedCategoryIds,
                       @RequestParam(value = "page", required = false) String page,
                       @RequestParam(value = "keyword", required = false) String keyword) {

        if (productId == null) {
            return "redirect:/index.do";
        }

        Product product = productService.getProduct(productId);
        if (product == null) {
            return "redirect:/index.do";
        }

        List<Category> categories = productCategoryService.getCategoriesByProductId(productId);
        List<ProductDetailSection> detailSections =
                productDetailSectionService.getSectionsByProductId(productId);

        updateRecentProducts(session, product);

        model.addAttribute("product", product);
        model.addAttribute("categories", categories);
        model.addAttribute("detailSections", detailSections);
        model.addAttribute("selectedCategoryIds", selectedCategoryIds);
        model.addAttribute("currentPageFromList", page);
        model.addAttribute("keyword", keyword);

        return "shop/product/product_view";
    }

    @SuppressWarnings("unchecked")
    private void updateRecentProducts(HttpSession session, Product product) {
        List<Product> recentProducts =
                (List<Product>) session.getAttribute("recentProducts");

        if (recentProducts == null) {
            recentProducts = new LinkedList<>();
        }

        recentProducts.removeIf(p -> p.getProductId() == product.getProductId());
        recentProducts.add(0, product);

        while (recentProducts.size() > 5) {
            recentProducts.remove(recentProducts.size() - 1);
        }

        session.setAttribute("recentProducts", recentProducts);
    }
}