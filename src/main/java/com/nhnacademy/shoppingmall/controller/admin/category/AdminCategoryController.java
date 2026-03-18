package com.nhnacademy.shoppingmall.controller.admin.category;

import com.nhnacademy.shoppingmall.category.domain.Category;
import com.nhnacademy.shoppingmall.category.service.CategoryService;
import com.nhnacademy.shoppingmall.common.page.Page;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/category")
@RequiredArgsConstructor
public class AdminCategoryController {

    private final CategoryService categoryService;

    @PostMapping("/deleteAction.do")
    public String deleteAction(HttpServletRequest req, HttpServletResponse resp) {
        int categoryId = Integer.parseInt(req.getParameter("categoryId"));
        categoryService.deleteCategory(categoryId);
        return "redirect:/admin/category/list.do";
    }

    @GetMapping("/list.do")
    public String list(HttpServletRequest req, HttpServletResponse resp) {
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

    @GetMapping( "/register.do")
    public String register(HttpServletRequest req, HttpServletResponse resp) {
        return "/admin/category/category_register";
    }

    @PostMapping("/registerAction.do")
    public String registerAction(HttpServletRequest req, HttpServletResponse resp) {
        String categoryName = req.getParameter("categoryName");
        int sortOrder = Integer.parseInt(req.getParameter("sortOrder"));

        Category category = new Category(0, categoryName, sortOrder);
        categoryService.saveCategory(category);

        return "redirect:/admin/category/list.do";
    }

    @GetMapping("/update.do")
    public String update(HttpServletRequest req, HttpServletResponse resp) {
        int categoryId = Integer.parseInt(req.getParameter("categoryId"));
        req.setAttribute("category", categoryService.getCategory(categoryId));
        return "/admin/category/category_update";
    }

    @PostMapping( "/updateAction.do")
    public String updateAction(HttpServletRequest req, HttpServletResponse resp) {
        int categoryId = Integer.parseInt(req.getParameter("categoryId"));
        String categoryName = req.getParameter("categoryName");
        int sortOrder = Integer.parseInt(req.getParameter("sortOrder"));

        Category category = new Category(categoryId, categoryName, sortOrder);
        categoryService.updateCategory(category);

        return "redirect:/admin/category/list.do";
    }
}
