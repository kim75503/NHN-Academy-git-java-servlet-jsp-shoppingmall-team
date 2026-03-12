package com.nhnacademy.shoppingmall.controller.admin.category;

import com.nhnacademy.shoppingmall.category.domain.Category;
import com.nhnacademy.shoppingmall.category.repository.impl.CategoryRepositoryImpl;
import com.nhnacademy.shoppingmall.category.service.CategoryService;
import com.nhnacademy.shoppingmall.category.service.impl.CategoryServiceImpl;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.page.Page;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RequestMapping(method = RequestMapping.Method.GET, value = "/admin/category/list.do")
public class AdminCategoryListController implements BaseController {

    private final CategoryService categoryService =
            new CategoryServiceImpl(new CategoryRepositoryImpl());

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        int page = 1;
        String pageParam = req.getParameter("page");

        if (pageParam != null && !pageParam.isBlank()) {
            page = Integer.parseInt(pageParam);
        }

        int size = 10;

        Page<Category> categoryPage = categoryService.getCategoryPage(page, size);

        long totalCount = categoryPage.getTotalCount();
        int totalPage = (int) Math.ceil((double) totalCount / size);

        if (totalPage == 0) {
            totalPage = 1;
        }

        req.setAttribute("categoryPage", categoryPage);
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPage", totalPage);

        return "/admin/category/category_list";
    }
}