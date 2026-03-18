//package com.nhnacademy.shoppingmall.controller.order;
//
//import com.nhnacademy.shoppingmall.common.event.OrderEventPublisher;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.order.domain.OrderStatus;
//import com.nhnacademy.shoppingmall.order.repository.OrderDetailRepository;
//import com.nhnacademy.shoppingmall.order.repository.OrderRepository;
//import com.nhnacademy.shoppingmall.order.repository.impl.OrderDetailRepositoryImpl;
//import com.nhnacademy.shoppingmall.order.repository.impl.OrderRepositoryImpl;
//import com.nhnacademy.shoppingmall.order.service.OrderService;
//import com.nhnacademy.shoppingmall.order.service.impl.OrderServiceImpl;
//import com.nhnacademy.shoppingmall.point.listener.OrderPointPaymentListener;
//import com.nhnacademy.shoppingmall.point.listener.OrderPointRewardListener;
//import com.nhnacademy.shoppingmall.point.repository.impl.PointHistoryRepositoryImpl;
//import com.nhnacademy.shoppingmall.point.service.impl.PointServiceImpl;
//import com.nhnacademy.shoppingmall.product.listener.OrderStockListener;
//import com.nhnacademy.shoppingmall.product.repository.impl.ProductRepositoryImpl;
//import com.nhnacademy.shoppingmall.product.service.ProductService;
//import com.nhnacademy.shoppingmall.product.service.impl.ProductServiceImpl;
//import com.nhnacademy.shoppingmall.productcategory.repository.impl.ProductCategoryRepositoryImpl;
//import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
//import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//@RequestMapping(method = Method.POST, value = "/admin/order/update-status.do")
//public class AdminOrderStatusUpdateController implements BaseController {
//    private final OrderService orderService;
//
//    public AdminOrderStatusUpdateController() {
//        OrderRepository orderRepository = new OrderRepositoryImpl();
//        OrderDetailRepository orderDetailRepository = new OrderDetailRepositoryImpl();
//        ProductService productService = new ProductServiceImpl(new ProductRepositoryImpl(), new ProductCategoryRepositoryImpl());
//        PointServiceImpl pointService = new PointServiceImpl(new PointHistoryRepositoryImpl(), new UserRepositoryImpl());
//
//        OrderEventPublisher publisher = new OrderEventPublisher();
//        publisher.addListener(new OrderStockListener(productService));
//        publisher.addListener(new OrderPointPaymentListener(pointService));
//        publisher.addListener(new OrderPointRewardListener(pointService));
//
//
//        this.orderService = new OrderServiceImpl(
//                orderRepository,
//                orderDetailRepository,
//                productService,
//                publisher
//
//        );
//    }
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        Long orderId = Long.parseLong(req.getParameter("orderId"));
//        OrderStatus newStatus = OrderStatus.valueOf(req.getParameter("newStatus"));
//        RequestChannel requestChannel = (RequestChannel) req.getServletContext().getAttribute("requestChannel");
//
//        orderService.updateOrderStatus(orderId, newStatus, requestChannel);
//
//        return "redirect:/admin/order/list.do";
//    }
//}