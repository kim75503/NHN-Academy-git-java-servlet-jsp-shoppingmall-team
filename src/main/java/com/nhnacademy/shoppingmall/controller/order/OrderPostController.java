//package com.nhnacademy.shoppingmall.controller.order;
//
//import com.nhnacademy.shoppingmall.cart.domain.Cart;
//import com.nhnacademy.shoppingmall.cart.domain.CartItem;
//import com.nhnacademy.shoppingmall.common.event.OrderEventPublisher;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.common.util.OrderNumberUtil;
//import com.nhnacademy.shoppingmall.order.domain.Order;
//import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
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
//import com.nhnacademy.shoppingmall.point.service.PointService;
//import com.nhnacademy.shoppingmall.point.service.impl.PointServiceImpl;
//import com.nhnacademy.shoppingmall.product.listener.OrderStockListener;
//import com.nhnacademy.shoppingmall.product.repository.impl.ProductRepositoryImpl;
//import com.nhnacademy.shoppingmall.product.service.ProductService;
//import com.nhnacademy.shoppingmall.product.service.impl.ProductServiceImpl;
//import com.nhnacademy.shoppingmall.productcategory.repository.impl.ProductCategoryRepositoryImpl;
//import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import java.io.IOException;
//import java.time.LocalDateTime;
//import java.util.Arrays;
//import java.util.List;
//import java.util.stream.Collectors;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@RequestMapping(method = Method.POST, value = "/orderAction.do")
//public class OrderPostController implements BaseController {
//    private final OrderService orderService;
//
//    public OrderPostController() {
//        OrderRepository orderRepository = new OrderRepositoryImpl();
//        OrderDetailRepository orderDetailRepository = new OrderDetailRepositoryImpl();
//        ProductService productService = new ProductServiceImpl(new ProductRepositoryImpl(),
//                new ProductCategoryRepositoryImpl());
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
//        HttpSession session = req.getSession(false);
//        User user = (User) session.getAttribute("user");
//        Cart cart = (Cart) session.getAttribute("cart");
//
//        String[] checkedProductIds = req.getParameterValues("checkoutItems");
//
//        if (checkedProductIds == null || checkedProductIds.length == 0) {
//            throw new RuntimeException("선택된 상품이 없습니다.");
//        }
//
//        List<Integer> selectedIds = Arrays.stream(checkedProductIds)
//                .map(Integer :: parseInt)
//                .collect(Collectors.toList());
//
//        List<CartItem> selectedItems = cart.getCartItems().stream()
//                .filter(item -> selectedIds.contains(item.getProductId()))
//                .collect(Collectors.toList());
//
//        int totalAmount = selectedItems.stream()
//                .mapToInt(item -> item.getPrice() * item.getQuantity())
//                .sum();
//
//        try {
//            Order order = new Order();
//            order.setUserId(user.getUserId());
//            order.setOrderNumber(OrderNumberUtil.generateOrderNumber());
//            order.setOrderStatus(OrderStatus.COMPLETED_PAYMENT);
//            order.setTotalAmount(totalAmount);
//            order.setOrderedAt(LocalDateTime.now());
//
//            List<OrderDetail> details = selectedItems.stream().map(item -> {
//                OrderDetail detail = new OrderDetail();
//                detail.setProductId(item.getProductId());
//                detail.setQuantity(item.getQuantity());
//                detail.setUnitPrice(item.getPrice());
//                return detail;
//            }).collect(Collectors.toList());
//
//            RequestChannel requestChannel = (RequestChannel) req.getServletContext().getAttribute("requestChannel");
//            orderService.placeOrder(order, details, requestChannel);
//
//            for (Integer productId : selectedIds) {
//                cart.removeItem(productId);
//            }
//
//            user.setUserPoint(user.getUserPoint() - order.getTotalAmount());
//            session.setAttribute("user", user);
//
//            return "redirect:/order/success.do?orderNo=" + order.getOrderNumber();
//
//        } catch (Exception e) {
//            log.error("주문 실패: {}", e.getMessage());
//            throw new RuntimeException("주문 처리 중 오류 발생: " + e.getMessage());
//        }
//    }
//}