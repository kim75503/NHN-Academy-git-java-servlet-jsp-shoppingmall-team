package com.nhnacademy.shoppingmall.controller.auth;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.cart.listener.CartSyncListener;
import com.nhnacademy.shoppingmall.cart.repository.impl.CartRepositoryImpl;
import com.nhnacademy.shoppingmall.cart.service.impl.CartServiceImpl;
import com.nhnacademy.shoppingmall.common.event.UserEventPublisher;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Slf4j
@Controller
public class LogoutController   {


    private final UserService userService;


    public LogoutController() {
        UserEventPublisher publisher = new UserEventPublisher();
        publisher.addListener(new CartSyncListener(new CartServiceImpl(new CartRepositoryImpl())));

        this.userService = new UserServiceImpl(new UserRepositoryImpl(), publisher);
    }

    @RequestMapping(method = RequestMethod.POST, value = "/logoutAction.do")
    public String execute(HttpServletRequest req , HttpServletResponse res){
        HttpSession session = req.getSession(false);

        if(session != null ){
            User user = (User) session.getAttribute("user");
            Cart cart = (Cart) session.getAttribute("cart");
            RequestChannel requestChannel = (RequestChannel) req.getServletContext().getAttribute("requestChannel");

            userService.doLogout(user, cart, requestChannel);

            session.invalidate();
            log.info("사용자 로그아웃 완료: {}", (user != null ? user.getUserId() : "Unknown"));
        }
        return "redirect:/index.do";
    }
}