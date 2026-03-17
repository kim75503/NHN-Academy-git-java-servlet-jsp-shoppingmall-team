package com.nhnacademy.shoppingmall.controller.product;

import com.nhnacademy.shoppingmall.category.domain.Category;
import com.nhnacademy.shoppingmall.category.repository.impl.CategoryRepositoryImpl;
import com.nhnacademy.shoppingmall.category.service.CategoryService;
import com.nhnacademy.shoppingmall.category.service.impl.CategoryServiceImpl;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.product.service.ProductService;
import com.nhnacademy.shoppingmall.product.service.impl.ProductServiceImpl;
import com.nhnacademy.shoppingmall.productcategory.repository.impl.ProductCategoryRepositoryImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.*;

@RequestMapping(method = RequestMapping.Method.GET, value = "/product/list.do")
public class ProductListController implements BaseController {

    private final ProductService productService =
            new ProductServiceImpl(new ProductRepositoryImpl(), new ProductCategoryRepositoryImpl());

    private final CategoryService categoryService =
            new CategoryServiceImpl(new CategoryRepositoryImpl());

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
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
}