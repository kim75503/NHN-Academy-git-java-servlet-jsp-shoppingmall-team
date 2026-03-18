//package com.nhnacademy.shoppingmall.controller.order;
//
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.common.page.Page;
//import com.nhnacademy.shoppingmall.order.domain.Order;
//import com.nhnacademy.shoppingmall.order.domain.OrderStatus;
//import com.nhnacademy.shoppingmall.order.repository.impl.OrderDetailRepositoryImpl;
//import com.nhnacademy.shoppingmall.order.repository.impl.OrderRepositoryImpl;
//import com.nhnacademy.shoppingmall.order.service.OrderService;
//import com.nhnacademy.shoppingmall.order.service.impl.OrderServiceImpl;
//import com.nhnacademy.shoppingmall.product.repository.impl.ProductRepositoryImpl;
//import com.nhnacademy.shoppingmall.product.service.impl.ProductServiceImpl;
//import com.nhnacademy.shoppingmall.productcategory.repository.impl.ProductCategoryRepositoryImpl;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.util.Optional;
//
//@RequestMapping(method = Method.GET, value = "/admin/order/list.do")
//public class AdminOrderListController {
//    private final OrderService orderService;
//    private static final int DEFAULT_PAGE_SIZE = 10;
//
//    public AdminOrderListController() {
//        this.orderService = new OrderServiceImpl(
//                new OrderRepositoryImpl(),
//                new OrderDetailRepositoryImpl(),
//                new ProductServiceImpl(new ProductRepositoryImpl(), new ProductCategoryRepositoryImpl()),
//                null
//        );
//    }
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        int page = Optional.ofNullable(req.getParameter("page"))
//                .map(Integer::parseInt)
//                .orElse(1);
//
//        String statusStr = req.getParameter("status");
//
//        OrderStatus status = null;
//        if (statusStr != null && !statusStr.isEmpty() && !"ALL".equals(statusStr)) {
//            status = OrderStatus.valueOf(statusStr);
//        }
//
//        Page<Order> orderPage = orderService.getAllOrderList(status, page, DEFAULT_PAGE_SIZE);
//        req.setAttribute("orderPage", orderPage);
//        req.setAttribute("currentStatus", statusStr != null ? statusStr : "ALL");
//        req.setAttribute("orderStatuses", OrderStatus.values());
//        return "/admin/order/order_list";
//    }
//}
