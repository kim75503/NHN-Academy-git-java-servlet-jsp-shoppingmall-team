//package com.nhnacademy.shoppingmall.controller.order;
//
//import com.nhnacademy.shoppingmall.common.event.OrderEventPublisher;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.order.repository.OrderDetailRepository;
//import com.nhnacademy.shoppingmall.order.repository.OrderRepository;
//import com.nhnacademy.shoppingmall.order.repository.impl.OrderDetailRepositoryImpl;
//import com.nhnacademy.shoppingmall.order.repository.impl.OrderRepositoryImpl;
//import com.nhnacademy.shoppingmall.order.service.OrderService;
//import com.nhnacademy.shoppingmall.order.service.impl.OrderServiceImpl;
//import com.nhnacademy.shoppingmall.point.listener.OrderPointPaymentListener;
//import com.nhnacademy.shoppingmall.point.listener.OrderPointRewardListener;
//import com.nhnacademy.shoppingmall.point.repository.impl.PointHistoryRepositoryImpl;
//import com.nhnacademy.shoppingmall.point.service.PointService;
//import com.nhnacademy.shoppingmall.point.service.impl.PointServiceImpl;
//import com.nhnacademy.shoppingmall.product.listener.OrderStockListener;
//import com.nhnacademy.shoppingmall.product.repository.impl.ProductRepositoryImpl;
//import com.nhnacademy.shoppingmall.product.service.ProductService;
//import com.nhnacademy.shoppingmall.product.service.impl.ProductServiceImpl;
//import com.nhnacademy.shoppingmall.productcategory.repository.impl.ProductCategoryRepositoryImpl;
//import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
//import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//@RequestMapping(method = Method.POST, value = "/order/cancelAction.do")
//public class OrderCancelController implements BaseController {
//    private final OrderService orderService;
//
//    public OrderCancelController() {
//
//        OrderRepository orderRepository = new OrderRepositoryImpl();
//        OrderDetailRepository orderDetailRepository = new OrderDetailRepositoryImpl();
//        ProductService productService = new ProductServiceImpl(new ProductRepositoryImpl(), new ProductCategoryRepositoryImpl());
//        PointService pointService = new PointServiceImpl(new PointHistoryRepositoryImpl(), new UserRepositoryImpl());
//
//        OrderEventPublisher publisher = new OrderEventPublisher();
//
//        publisher.addListener(new OrderStockListener(productService));
//        publisher.addListener(new OrderPointPaymentListener(pointService));
//        publisher.addListener(new OrderPointRewardListener(pointService));
//
//        this.orderService = new OrderServiceImpl(
//                orderRepository,
//                orderDetailRepository,
//                productService,
//                publisher
//        );
//    }
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        String orderIdStr = req.getParameter("orderId");
//
//        if (orderIdStr != null) {
//            Long orderId = Long.parseLong(orderIdStr);
//            RequestChannel requestChannel = (RequestChannel) req.getServletContext().getAttribute("requestChannel");
//
//            orderService.cancelOrder(orderId, requestChannel);
//        }
//
//        return "redirect:/mypage/order-list.do";
//    }
//}