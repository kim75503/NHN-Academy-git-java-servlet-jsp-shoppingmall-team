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
//import com.nhnacademy.shoppingmall.point.repository.impl.PointHistoryRepositoryImpl;
//import com.nhnacademy.shoppingmall.point.service.impl.PointServiceImpl;
//import com.nhnacademy.shoppingmall.product.repository.impl.ProductRepositoryImpl;
//import com.nhnacademy.shoppingmall.product.service.impl.ProductServiceImpl;
//import com.nhnacademy.shoppingmall.productcategory.repository.impl.ProductCategoryRepositoryImpl;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import java.io.IOException;
//import java.util.Optional;
//
//@RequestMapping(method = Method.GET, value = "/mypage/order-list.do")
//public class OrderListFormController implements BaseController {
//    private final OrderService orderService;
//
//    public OrderListFormController() {
//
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
//        HttpSession session = req.getSession(false);
//        if (session == null || session.getAttribute("user") == null) {
//            return "redirect:/login.do";
//        }
//
//        User user = (User) session.getAttribute("user");
//
//        int page = Optional.ofNullable(req.getParameter("page"))
//                .map(Integer::parseInt)
//                .orElse(1);
//        int size = 10;
//
//        String statusStr = req.getParameter("status");
//        OrderStatus status = null;
//
//        if (statusStr != null && !statusStr.isEmpty() && !"ALL".equals(statusStr)) {
//            try {
//                status = OrderStatus.valueOf(statusStr);
//            } catch (IllegalArgumentException e) {
//                statusStr = "ALL";
//            }
//        } else {
//            statusStr = "ALL";
//        }
//
//        Page<Order> orderPage = orderService.getOrderList(user.getUserId(), status, page, size);
//
//        req.setAttribute("orderPage", orderPage);
//        req.setAttribute("currentPage", page);
//        req.setAttribute("currentStatus", statusStr);
//
//        return "shop/mypage/order_list";
//    }
//}