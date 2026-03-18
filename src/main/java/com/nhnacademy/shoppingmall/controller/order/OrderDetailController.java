//package com.nhnacademy.shoppingmall.controller.order;
//
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.order.dto.OrderDetailViewDto;
//import com.nhnacademy.shoppingmall.order.repository.impl.OrderDetailRepositoryImpl;
//import com.nhnacademy.shoppingmall.order.repository.impl.OrderRepositoryImpl;
//import com.nhnacademy.shoppingmall.order.service.OrderService;
//import com.nhnacademy.shoppingmall.order.service.impl.OrderServiceImpl;
//import com.nhnacademy.shoppingmall.point.repository.impl.PointHistoryRepositoryImpl;
//import com.nhnacademy.shoppingmall.point.service.impl.PointServiceImpl;
//import com.nhnacademy.shoppingmall.product.repository.impl.ProductRepositoryImpl;
//import com.nhnacademy.shoppingmall.product.service.impl.ProductServiceImpl;
//import com.nhnacademy.shoppingmall.productcategory.repository.impl.ProductCategoryRepositoryImpl;
//import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//@RequestMapping(method = Method.GET, value = "/mypage/order-detail.do")
//public class OrderDetailController implements BaseController {
//    private final OrderService orderService;
//
//    public OrderDetailController() {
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
//        String orderIdStr = req.getParameter("orderId");
//
//        if (orderIdStr == null) {
//            return "redirect:/mypage/order-list.do";
//        }
//
//        Long orderId = Long.parseLong(orderIdStr);
//
//        OrderDetailViewDto orderDetail = orderService.getOrderDetail(orderId);
//
//        req.setAttribute("orderDetail", orderDetail);
//
//        return "shop/order/order_detail";
//    }
//}