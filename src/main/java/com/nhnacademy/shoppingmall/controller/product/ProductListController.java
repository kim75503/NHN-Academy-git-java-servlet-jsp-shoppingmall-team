package com.nhnacademy.shoppingmall.controller.product;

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

import java.util.ArrayList;
import java.util.List;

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

        Page<Product> productPage = productService.getProductPage(page, size, categoryIds);

        int totalPage = (int) Math.ceil((double) productPage.getTotalCount() / size);
        if (totalPage == 0) {
            totalPage = 1;
        }

        req.setAttribute("productPage", productPage);
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPage", totalPage);
        req.setAttribute("selectedCategoryId", categoryIds);
        req.setAttribute("categories", categoryService.getCategories());

        return "shop/product/product_list";
    }
}