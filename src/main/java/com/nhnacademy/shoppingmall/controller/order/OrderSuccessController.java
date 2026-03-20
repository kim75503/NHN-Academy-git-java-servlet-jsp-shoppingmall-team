//package com.nhnacademy.shoppingmall.controller.order;
//
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.order.domain.Order;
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
//
//@RequestMapping(method = Method.GET, value = "/order/success.do")
//public class OrderSuccessController implements BaseController {
//    private final OrderService orderService;
//
//    public OrderSuccessController() {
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
//        String orderNumber = req.getParameter("orderNo");
//
//        if (orderNumber == null || orderNumber.isEmpty()) {
//            return "redirect:/index.do";
//        }
//
//        Order order = orderService.getOrderByOrderNumber(orderNumber);
//
//        if (order == null) {
//            return "redirect:/index.do";
//        }
//
//        int rewardPoint = order.getSavedPoint();
//
//        req.setAttribute("order", order);
//        req.setAttribute("rewardPoint", rewardPoint);
//
//        return "shop/order/order_success";
//    }
//}