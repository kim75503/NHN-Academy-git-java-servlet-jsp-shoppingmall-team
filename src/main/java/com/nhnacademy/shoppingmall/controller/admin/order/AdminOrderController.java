package com.nhnacademy.shoppingmall.controller.admin.order;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.domain.OrderStatus;
import com.nhnacademy.shoppingmall.order.service.OrderService;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import jakarta.servlet.ServletContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/order")
@RequiredArgsConstructor
public class AdminOrderController {
    private final OrderService orderService;
    private static final int DEFAULT_PAGE_SIZE = 10;


    @GetMapping("/list.do")
    public String list(Model model,
                       @RequestParam(name = "page", defaultValue = "1") int page,
                       @RequestParam(name = "status", required = false) String statusStr) {

        OrderStatus status = null;
        if (statusStr != null && !statusStr.isEmpty() && !"ALL".equals(statusStr)) {
            status = OrderStatus.valueOf(statusStr);
        }

        Page<Order> orderPage = orderService.getAllOrderList(status, page, DEFAULT_PAGE_SIZE);

        model.addAttribute("orderPage", orderPage);
        model.addAttribute("currentStatus", statusStr != null ? statusStr : "ALL");
        model.addAttribute("orderStatuses", OrderStatus.values());

        return "admin/order/order_list";
    }

    @PostMapping("/update-status.do")
    public String updateStatus(ServletContext servletContext,
                               @RequestParam("orderId") Long orderId,
                               @RequestParam("newStatus") OrderStatus newStatus) {

        RequestChannel requestChannel = (RequestChannel) servletContext.getAttribute("requestChannel");
        orderService.updateOrderStatus(orderId, newStatus, requestChannel);

        return "redirect:/admin/order/list.do";
    }
}