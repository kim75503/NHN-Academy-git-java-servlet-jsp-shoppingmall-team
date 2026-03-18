package com.nhnacademy.shoppingmall.controller.order;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.common.util.OrderNumberUtil;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import com.nhnacademy.shoppingmall.order.domain.OrderStatus;
import com.nhnacademy.shoppingmall.order.dto.CheckoutItemDto;
import com.nhnacademy.shoppingmall.order.dto.OrderDetailViewDto;
import com.nhnacademy.shoppingmall.order.service.OrderService;
import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.service.ProductService;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.domain.UserAddress;
import com.nhnacademy.shoppingmall.user.repository.UserAddressRepository;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    private final ProductService productService;
    private final UserAddressRepository addressRepository;

    @GetMapping("/order/form.do")
    public String orderForm(HttpSession session, Model model,
                            @RequestParam("productIds") Integer[] productIdArray,
                            @RequestParam(name = "quantity", required = false) String directQuantity) {
        
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login.do";

        List<Integer> productIds = Arrays.asList(productIdArray);
        List<Product> products = productService.getProductsByIds(productIds);
        Cart sessionCart = (Cart) session.getAttribute("cart");

        List<CheckoutItemDto> checkoutItems = products.stream().map(product -> {
            int quantity = (directQuantity != null) ? Integer.parseInt(directQuantity) :
                sessionCart.getCartItems().stream()
                    .filter(item -> item.getProductId() == product.getProductId())
                    .map(CartItem::getQuantity).findFirst().orElse(0);

            return new CheckoutItemDto(product.getProductId(), product.getProductName(),
                    product.getProductPrice(), quantity, product.getThumbImage());
        }).collect(Collectors.toList());

        model.addAttribute("userAddresses", addressRepository.findAllByUserId(user.getUserId()));
        model.addAttribute("checkoutItems", checkoutItems);
        model.addAttribute("totalPrice", checkoutItems.stream().mapToInt(i -> i.getUnitPrice() * i.getQuantity()).sum());

        return "shop/order/order_form";
    }

    /**
     * 주문 실행 (결제 처리)
     */
    @PostMapping("/orderAction.do")
    public String orderAction(HttpSession session, ServletContext servletContext,
                              @RequestParam("checkoutItems") Integer[] selectedIds) {
        
        User user = (User) session.getAttribute("user");
        Cart cart = (Cart) session.getAttribute("cart");
        List<Integer> selectedIdList = Arrays.asList(selectedIds);

        List<CartItem> selectedItems = cart.getCartItems().stream()
                .filter(item -> selectedIdList.contains(item.getProductId()))
                .collect(Collectors.toList());

        Order order = new Order();
        order.setUserId(user.getUserId());
        order.setOrderNumber(OrderNumberUtil.generateOrderNumber());
        order.setOrderStatus(OrderStatus.COMPLETED_PAYMENT);
        order.setTotalAmount(selectedItems.stream().mapToInt(item -> item.getPrice() * item.getQuantity()).sum());
        order.setOrderedAt(LocalDateTime.now());

        List<OrderDetail> details = selectedItems.stream().map(item -> {
            OrderDetail d = new OrderDetail();
            d.setProductId(item.getProductId());
            d.setQuantity(item.getQuantity());
            d.setUnitPrice(item.getPrice());
            return d;
        }).collect(Collectors.toList());

        RequestChannel requestChannel = (RequestChannel) servletContext.getAttribute("requestChannel");
        orderService.placeOrder(order, details, requestChannel);

        selectedIdList.forEach(cart::removeItem);
        user.setUserPoint(user.getUserPoint() - order.getTotalAmount());
        session.setAttribute("user", user);

        return "redirect:/order/success.do?orderNo=" + order.getOrderNumber();
    }

    /**
     * 주문 성공 페이지
     */
    @GetMapping("/order/success.do")
    public String orderSuccess(@RequestParam("orderNo") String orderNo, Model model) {
        Order order = orderService.getOrderByOrderNumber(orderNo);
        if (order == null) return "redirect:/index.do";

        model.addAttribute("order", order);
        model.addAttribute("rewardPoint", order.getSavedPoint());
        return "shop/order/order_success";
    }

    /**
     * 마이페이지 주문 내역 조회
     */
    @GetMapping("/mypage/order-list.do")
    public String myOrderList(HttpSession session, Model model,
                              @RequestParam(name = "page", defaultValue = "1") int page,
                              @RequestParam(name = "status", defaultValue = "ALL") String statusStr) {
        
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login.do";

        OrderStatus status = "ALL".equals(statusStr) ? null : OrderStatus.valueOf(statusStr);
        Page<Order> orderPage = orderService.getOrderList(user.getUserId(), status, page, 10);

        model.addAttribute("orderPage", orderPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("currentStatus", statusStr);
        return "shop/mypage/order_list";
    }

    /**
     * 주문 상세 조회
     */
    @GetMapping("/mypage/order-detail.do")
    public String orderDetail(@RequestParam("orderId") Long orderId, Model model) {
        OrderDetailViewDto orderDetail = orderService.getOrderDetail(orderId);
        model.addAttribute("orderDetail", orderDetail);
        return "shop/order/order_detail";
    }

    /**
     * 주문 취소 처리
     */
    @PostMapping("/order/cancelAction.do")
    public String cancelOrder(@RequestParam("orderId") Long orderId, ServletContext servletContext) {
        RequestChannel requestChannel = (RequestChannel) servletContext.getAttribute("requestChannel");
        orderService.cancelOrder(orderId, requestChannel);
        return "redirect:/mypage/order-list.do";
    }
}