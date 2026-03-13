package com.nhnacademy.shoppingmall.controller.product;

import com.nhnacademy.shoppingmall.category.domain.Category;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.product.domain.Product;

import com.nhnacademy.shoppingmall.product.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.product.service.ProductService;
import com.nhnacademy.shoppingmall.product.service.impl.ProductServiceImpl;

import com.nhnacademy.shoppingmall.productcategory.repository.impl.ProductCategoryRepositoryImpl;
import com.nhnacademy.shoppingmall.productcategory.service.ProductCategoryService;
import com.nhnacademy.shoppingmall.productcategory.service.impl.ProductCategoryServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

@RequestMapping(method = RequestMapping.Method.GET, value = "/product/view.do")
public class ProductViewController implements BaseController {

    private final ProductService productService =
            new ProductServiceImpl(new ProductRepositoryImpl(), new ProductCategoryRepositoryImpl());

    private final ProductCategoryService productCategoryService =
            new ProductCategoryServiceImpl(new ProductCategoryRepositoryImpl());

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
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
