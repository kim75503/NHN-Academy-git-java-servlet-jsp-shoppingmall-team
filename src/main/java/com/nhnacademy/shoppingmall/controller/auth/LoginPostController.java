//package com.nhnacademy.shoppingmall.controller.auth;
//
//import com.nhnacademy.shoppingmall.cart.domain.Cart;
//import com.nhnacademy.shoppingmall.cart.listener.CartSyncListener;
//import com.nhnacademy.shoppingmall.cart.repository.impl.CartRepositoryImpl;
//import com.nhnacademy.shoppingmall.cart.service.CartService;
//import com.nhnacademy.shoppingmall.cart.service.impl.CartServiceImpl;
//import com.nhnacademy.shoppingmall.common.event.UserEventPublisher;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.point.listener.UserPointRewardListener;
//import com.nhnacademy.shoppingmall.point.repository.impl.PointHistoryRepositoryImpl;
//import com.nhnacademy.shoppingmall.point.service.impl.PointServiceImpl;
//import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
//import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
//import com.nhnacademy.shoppingmall.user.service.UserService;
//import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@RequestMapping(method = RequestMapping.Method.POST, value = "/loginAction.do")
//public class LoginPostController implements BaseController {
//
//    private final UserService userService;
//    private final CartService cartService;
//
//    public LoginPostController() {
//        UserEventPublisher userEventPublisher = new UserEventPublisher();
//
//        userEventPublisher.addListener(new UserPointRewardListener(
//                new PointServiceImpl(new PointHistoryRepositoryImpl(), new UserRepositoryImpl())));
//        userEventPublisher.addListener(new CartSyncListener(
//                new CartServiceImpl(new CartRepositoryImpl())));
//
//        this.userService = new UserServiceImpl(new UserRepositoryImpl(), userEventPublisher);
//        this.cartService = new CartServiceImpl(new CartRepositoryImpl());
//    }
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        String userId = req.getParameter("user_id");
//        String userPassword = req.getParameter("user_password");
//
//        try {
//            HttpSession session = req.getSession(true);
//
//            RequestChannel requestChannel = (RequestChannel) req.getServletContext().getAttribute("requestChannel");
//            Cart guestCart = (Cart) session.getAttribute("cart");
//
//            User user = userService.doLogin(userId, userPassword, guestCart, requestChannel);
//
//            session.setAttribute("user", user);
//            session.setMaxInactiveInterval(60 * 60);
//
//            Cart dbCart = cartService.getCartByUserId(user.getUserId());
//            session.setAttribute("cart", dbCart);
//
//            return "redirect:/index.do";
//
//        } catch (UserNotFoundException e) {
//            req.setAttribute("loginFail", true);
//            req.setAttribute("errorMessage", e.getMessage());
//            return "shop/login/login_form";
//        }
//    }
//}
