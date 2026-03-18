package com.nhnacademy.shoppingmall.controller.product;

import com.nhnacademy.shoppingmall.category.domain.Category;
import com.nhnacademy.shoppingmall.category.service.CategoryService;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.service.ProductService;
import com.nhnacademy.shoppingmall.productcategory.service.ProductCategoryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final ProductCategoryService productCategoryService;

    @GetMapping("/list.do")
    public String list(HttpServletRequest req, HttpServletResponse resp) {
        int page = 1;
        String pageParam = req.getParameter("page");
        if (pageParam != null && !pageParam.isBlank()) {
            page = Integer.parseInt(pageParam);
        }

        List<Integer> categoryIds = new ArrayList<>();
        String[] categoryParams = req.getParameterValues("categoryId");

        if(categoryParams != null){
            for(String categoryIdParam : categoryParams){
                if(categoryIdParam != null && !categoryIdParam.isBlank()){
                    categoryIds.add(Integer.parseInt(categoryIdParam));
                }
            }
        }

        int size = 9;

        String[] categoryIdParams = req.getParameterValues("categoryId");
        List<String> selectedCategoryIds = new ArrayList<>();

        if (categoryIdParams != null) {
            selectedCategoryIds = Arrays.asList(categoryIdParams);
        }

        String keyword = req.getParameter("keyword");
        if(keyword != null){
            keyword = keyword.trim();
            if(keyword.isEmpty()){
                keyword = null;
            }
        }

        Category recommendedCategory = null;
        List<Product> recommendedProducts = Collections.emptyList();

        if(keyword != null && !keyword.isBlank()){
            recommendedCategory = categoryService.getTopPriorityCategoryByKeyword(keyword);

            if(recommendedCategory != null){
                recommendedProducts = productService.getTopProductsByCategoryId(recommendedCategory.getCategoryId(), 4);
            }
        }

        Page<Product> productPage = productService.getProductPage(page, size, categoryIds, keyword);

        int totalPage = (int) Math.ceil((double) productPage.getTotalCount() / size);
        if (totalPage == 0) {
            totalPage = 1;
        }

        req.setAttribute("productPage", productPage);
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPage", totalPage);
        req.setAttribute("selectedCategoryId", categoryIds);
        req.setAttribute("categories", categoryService.getCategories());
        req.setAttribute("selectedCategoryIds", selectedCategoryIds);
        req.setAttribute("keyword", keyword);
        req.setAttribute("recommendedCategory", recommendedCategory);
        req.setAttribute("recommendedProducts", recommendedProducts);

        return "shop/product/product_list";
    }

    @GetMapping("/view.do")
    public String view(HttpServletRequest req, HttpServletResponse resp) {
        String productIdParam = req.getParameter("productId");

        if (productIdParam == null || productIdParam.isBlank()) {
            return "redirect:/index.do";
        }

        int productId;
        try {
            productId = Integer.parseInt(productIdParam);
        } catch (NumberFormatException e) {
            return "redirect:/index.do";
        }

        Product product = productService.getProduct(productId);
        if (product == null) {
            return "redirect:/index.do";
        }
        List<Category> categories = productCategoryService.getCategoriesByProductId(productId);

        updateRecentProducts(req, product);

        String[] selectedCategoryIds = req.getParameterValues("categoryId");
        String page = req.getParameter("page");
        String keyword = req.getParameter("keyword");

        req.setAttribute("product", product);
        req.setAttribute("categories", categories);
        req.setAttribute("selectedCategoryIds", selectedCategoryIds);
        req.setAttribute("currentPageFromList", page);
        req.setAttribute("keyword", keyword);

        return "shop/product/product_view";
    }

    @SuppressWarnings("unchecked")
    private void updateRecentProducts(HttpServletRequest req, Product product) {
        List<Product> recentProducts =
                (List<Product>) req.getSession().getAttribute("recentProducts");

        if (recentProducts == null) {
            recentProducts = new java.util.LinkedList<>();
        }

        recentProducts.removeIf(p -> p.getProductId() == product.getProductId());
        recentProducts.add(0, product);

        while (recentProducts.size() > 5) {
            recentProducts.remove(recentProducts.size() - 1);
        }

        req.getSession().setAttribute("recentProducts", recentProducts);
    }
}