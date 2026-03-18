//package com.nhnacademy.shoppingmall.controller.order;
//
//import com.nhnacademy.shoppingmall.cart.domain.Cart;
//import com.nhnacademy.shoppingmall.cart.domain.CartItem;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.order.dto.CheckoutItemDto; // DTO 사용
//import com.nhnacademy.shoppingmall.product.domain.Product;
//import com.nhnacademy.shoppingmall.product.repository.impl.ProductRepositoryImpl;
//import com.nhnacademy.shoppingmall.product.service.ProductService;
//import com.nhnacademy.shoppingmall.product.service.impl.ProductServiceImpl;
//import com.nhnacademy.shoppingmall.productcategory.repository.impl.ProductCategoryRepositoryImpl;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import com.nhnacademy.shoppingmall.user.domain.UserAddress;
//import com.nhnacademy.shoppingmall.user.repository.UserAddressRepository;
//import com.nhnacademy.shoppingmall.user.repository.impl.UserAddressRepositoryImpl;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import java.io.IOException;
//import java.util.Arrays;
//import java.util.List;
//import java.util.stream.Collectors;
//
//@RequestMapping(method = Method.GET, value = "/order/form.do")
//public class OrderFormController implements BaseController {
//    private final ProductService productService;
//
//    public OrderFormController() {
//        this.productService = new ProductServiceImpl(new ProductRepositoryImpl(), new ProductCategoryRepositoryImpl());
//    }
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        HttpSession session = req.getSession(false);
//        User user = (User)session.getAttribute("user");
//
//        if (session == null || session.getAttribute("user") == null) {
//            return "redirect:/login.do";
//        }
//
//        String[] productIdArray = req.getParameterValues("productIds");
//        String directQuantity = req.getParameter("quantity");
//
//        if (productIdArray == null || productIdArray.length == 0) {
//            return "redirect:/cart/view.do";
//        }
//
//        List<Integer> productIds = Arrays.stream(productIdArray)
//                .map(Integer::parseInt)
//                .collect(Collectors.toList());
//
//        List<Product> products = productService.getProductsByIds(productIds);
//
//        Cart sessionCart = (Cart) session.getAttribute("cart");
//
//        List<CheckoutItemDto> checkoutItems = products.stream().map(product -> {
//            int quantity = 0;
//
//            if (directQuantity != null) {
//                quantity = Integer.parseInt(directQuantity);
//            }
//            else if (sessionCart != null) {
//                quantity = sessionCart.getCartItems().stream()
//                        .filter(item -> item.getProductId() == product.getProductId())
//                        .map(CartItem::getQuantity)
//                        .findFirst()
//                        .orElse(0);
//            }
//
//            return new CheckoutItemDto(
//                    product.getProductId(),
//                    product.getProductName(),
//                    product.getProductPrice(),
//                    quantity,
//                    product.getThumbImage()
//            );
//        }).collect(Collectors.toList());
//
//        int totalPrice = checkoutItems.stream()
//                .mapToInt(item -> item.getUnitPrice() * item.getQuantity())
//                .sum();
//
//        UserAddressRepository addressRepository = new UserAddressRepositoryImpl();
//
//        List<UserAddress> addressList = addressRepository.findAllByUserId(user.getUserId());
//
//
//        req.setAttribute("userAddresses", addressList);
//        req.setAttribute("checkoutItems", checkoutItems);
//        req.setAttribute("totalPrice", totalPrice);
//
//        return "shop/order/order_form";
//    }
//}