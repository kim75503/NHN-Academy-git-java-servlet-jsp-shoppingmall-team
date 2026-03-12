package com.nhnacademy.shoppingmall.controller.auth;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.cart.repository.CartRepository;
import com.nhnacademy.shoppingmall.cart.repository.impl.CartRepositoryImpl;
import com.nhnacademy.shoppingmall.cart.service.CartService;
import com.nhnacademy.shoppingmall.cart.service.impl.CartServiceImpl;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.thread.request.impl.CartSyncRequest;
import com.nhnacademy.shoppingmall.user.domain.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping(method = RequestMapping.Method.POST, value = "/logoutAction.do")
public class LogoutController implements BaseController {
    //todo#13-3 로그아웃 구현
    private final CartService cartService = new CartServiceImpl(new CartRepositoryImpl());
    @Override
    public String execute(HttpServletRequest req , HttpServletResponse res){

        HttpSession session = req.getSession(false);

        if(session != null ){
            User user = (User) session.getAttribute("user");
            Cart cart = (Cart) session.getAttribute("cart");

            if(user != null && cart != null) {
                RequestChannel requestChannel = (RequestChannel) req.getServletContext().getAttribute("requestChannel");

                if(requestChannel != null) {
                    List<CartItem> finalItems = cart.getCartItems();

                    CartSyncRequest syncRequest = new CartSyncRequest(user.getUserId(), finalItems, cartService);
                    try {
                        requestChannel.addRequest(syncRequest);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        log.error("장바구니 동기화 요청 중 인터럽트 발생: {}", user.getUserId());
                    }
                }
            }
            session.invalidate();
        }
        return "redirect:/index.do";
    }
}
