package com.nhnacademy.shoppingmall.controller.admin;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.repository.impl.OrderDetailRepositoryImpl;
import com.nhnacademy.shoppingmall.order.repository.impl.OrderRepositoryImpl;
import com.nhnacademy.shoppingmall.order.service.OrderService;
import com.nhnacademy.shoppingmall.order.service.impl.OrderServiceImpl;
import com.nhnacademy.shoppingmall.product.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.product.service.impl.ProductServiceImpl;
import com.nhnacademy.shoppingmall.productcategory.repository.impl.ProductCategoryRepositoryImpl;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequestMapping(method = RequestMapping.Method.GET, value = "/admin/index.do")
public class AdminMainController implements BaseController {
    private final OrderService orderService = new OrderServiceImpl(
            new OrderRepositoryImpl(),
            new OrderDetailRepositoryImpl(),
            new ProductServiceImpl(new ProductRepositoryImpl(), new ProductCategoryRepositoryImpl()),
            null);
    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl(), null);

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("todayOrderCount", orderService.countTodayOrders());
        stats.put("todaySalesAmount", orderService.sumTodaySalesAmount());
          stats.put("todayUserCount", userService.getAllUserCount());


        List<Order> recentOrders = orderService.getRecentOrders(10);

        req.setAttribute("stats", stats);
        req.setAttribute("recentOrders", recentOrders);

        return "/admin/index";
    }
}