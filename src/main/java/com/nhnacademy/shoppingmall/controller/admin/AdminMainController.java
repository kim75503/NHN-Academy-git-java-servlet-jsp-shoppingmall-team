package com.nhnacademy.shoppingmall.controller.admin;


import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.service.OrderService;
import com.nhnacademy.shoppingmall.user.service.UserService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@RequestMapping("/admin")
@RequiredArgsConstructor
@Controller
public class AdminMainController{
    private final OrderService orderService;
    private final UserService userService;

    @GetMapping("/index.do")

    public String adminPage(Model model) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("todayOrderCount", orderService.countTodayOrders());
        stats.put("todaySalesAmount", orderService.sumTodaySalesAmount());
          stats.put("todayUserCount", userService.getAllUserCount());


        List<Order> recentOrders = orderService.getRecentOrders(10);

        model.addAttribute("stats", stats);
        model.addAttribute("recentOrders", recentOrders);

        return "/admin/index";
    }
}