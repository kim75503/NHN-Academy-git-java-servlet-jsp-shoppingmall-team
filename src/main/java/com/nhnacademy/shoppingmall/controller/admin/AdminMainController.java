package com.nhnacademy.shoppingmall.controller.admin;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

@RequestMapping(method = RequestMapping.Method.GET, value = "/admin/index.do")
public class AdminMainController implements BaseController {
//    private final OrderService orderService = new OrderServiceImpl(new OrderRepositoryImpl());
    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl());

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        Map<String, Object> stats = new HashMap<>();
//        stats.put("todayOrderCount", orderService.countTodayOrders());
//        stats.put("todaySalesAmount", orderService.sumTodaySalesAmount());
          stats.put("todayUserCount", userService.getAllUserCount());


//        List<Order> recentOrders = orderService.getRecentOrders(5);

        req.setAttribute("stats", stats);
//        req.setAttribute("recentOrders", recentOrders);

        return "/admin/index";
    }
}