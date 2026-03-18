//package com.nhnacademy.shoppingmall.controller.auth;
//
//import com.nhnacademy.shoppingmall.cart.domain.Cart;
//import com.nhnacademy.shoppingmall.cart.listener.CartSyncListener;
//import com.nhnacademy.shoppingmall.cart.repository.impl.CartRepositoryImpl;
//import com.nhnacademy.shoppingmall.cart.service.impl.CartServiceImpl;
//import com.nhnacademy.shoppingmall.common.event.UserEventPublisher;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
//import com.nhnacademy.shoppingmall.user.service.UserService;
//import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@RequestMapping(method = RequestMapping.Method.POST, value = "/logoutAction.do")
//public class LogoutController implements BaseController {
//    private final UserService userService;
//
//    public LogoutController() {
//        UserEventPublisher publisher = new UserEventPublisher();
//        publisher.addListener(new CartSyncListener(new CartServiceImpl(new CartRepositoryImpl())));
//
//        this.userService = new UserServiceImpl(new UserRepositoryImpl(), publisher);
//    }
//
//    @Override
//    public String execute(HttpServletRequest req , HttpServletResponse res){
//        HttpSession session = req.getSession(false);
//
//        if(session != null ){
//            User user = (User) session.getAttribute("user");
//            Cart cart = (Cart) session.getAttribute("cart");
//            RequestChannel requestChannel = (RequestChannel) req.getServletContext().getAttribute("requestChannel");
//
//            userService.doLogout(user, cart, requestChannel);
//
//            session.invalidate();
//            log.info("사용자 로그아웃 완료: {}", (user != null ? user.getUserId() : "Unknown"));
//        }
//        return "redirect:/index.do";
//    }
//}
