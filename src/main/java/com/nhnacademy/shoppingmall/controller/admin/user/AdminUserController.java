package com.nhnacademy.shoppingmall.controller.admin;

import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.repository.impl.OrderDetailRepositoryImpl;
import com.nhnacademy.shoppingmall.order.repository.impl.OrderRepositoryImpl;
import com.nhnacademy.shoppingmall.order.service.OrderService;
import com.nhnacademy.shoppingmall.order.service.impl.OrderServiceImpl;
import com.nhnacademy.shoppingmall.product.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.product.service.impl.ProductServiceImpl;
import com.nhnacademy.shoppingmall.productcategory.repository.impl.ProductCategoryRepositoryImpl;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/user")
public class AdminUserController  {

    private final UserService userService;
    @GetMapping("/modify.do")
    public String modify(HttpServletRequest req, HttpServletResponse resp) {
        String userId = req.getParameter("user_id");
        User user = userService.getUser(userId);

        req.setAttribute("targetUser", user);
        return "/admin/user/user_modify";
    }

    @PostMapping("/update.do")
    public String update(HttpServletRequest req, HttpServletResponse resp) {
        String userId = req.getParameter("user_id");
        String name = req.getParameter("user_name");
        String birth = req.getParameter("user_birth");
        int point = Integer.parseInt(req.getParameter("user_point"));
        User.Auth auth = User.Auth.valueOf(req.getParameter("user_auth"));

        User user = userService.getUser(userId);
        User updatedUser = new User(
                user.getUserId(), name, user.getUserPassword(), birth,
                auth, point, user.getCreatedAt(), user.getLatestLoginAt()
        );

        userService.updateUser(updatedUser);

        return "redirect:/admin/user/list.do";
    }
}