package com.nhnacademy.shoppingmall.controller.admin.category;

import com.nhnacademy.shoppingmall.category.domain.Category;
import com.nhnacademy.shoppingmall.category.service.CategoryService;
import com.nhnacademy.shoppingmall.common.page.Page;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin/category")
@RequiredArgsConstructor
public class AdminCategoryController {

    private final CategoryService categoryService;

    @PostMapping("/deleteAction.do")
    public String deleteAction(@RequestParam("categoryId")int categoryId) {
        categoryService.deleteCategory(categoryId);
        return "redirect:/admin/category/list.do";
    }

    @GetMapping("/list.do")
    public String list(Model model, @RequestParam("page")String pageParam) {
        int page = 1;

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

        model.addAttribute("categoryPage", categoryPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);

        return "/admin/category/category_list";
    }

    @GetMapping( "/register.do")
    public String register() {
        return "/admin/category/category_register";
    }

    @PostMapping("/registerAction.do")
    public String registerAction(@RequestParam("categoryName")String categoryName,
                                 @RequestParam("sortOrder")int sortOrder) {
        Category category = new Category(0, categoryName, sortOrder);
        categoryService.saveCategory(category);

        return "redirect:/admin/category/list.do";
    }

    @GetMapping("/update.do")
    public String update(Model model,@RequestParam("categoryId")int categoryId) {
        model.addAttribute("category", categoryService.getCategory(categoryId));
        return "/admin/category/category_update";
    }

    @PostMapping( "/updateAction.do")
    public String updateAction(@RequestParam("categoryId")int categoryId,
                               @RequestParam("categoryName")String categoryName,
                               @RequestParam("sortOrder")int sortOrder) {
        Category category = new Category(categoryId, categoryName, sortOrder);
        categoryService.updateCategory(category);

        return "redirect:/admin/category/list.do";
    }
}
