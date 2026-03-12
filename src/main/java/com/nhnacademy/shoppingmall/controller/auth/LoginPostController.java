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
import com.nhnacademy.shoppingmall.thread.request.ChannelRequest;
import com.nhnacademy.shoppingmall.thread.request.impl.CartMergeRequest;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.util.List;
import javax.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping(method = RequestMapping.Method.POST,value = "/loginAction.do")
public class LoginPostController implements BaseController {

    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl());
    private final CartService cartService = new CartServiceImpl(new CartRepositoryImpl());
    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        //todo#13-2 로그인 구현, session은 60분동안 유지됩니다.
        String userId = req.getParameter("user_id");
        String userPassword = req.getParameter("user_password");

        try {
            User user = userService.doLogin(userId, userPassword);

            HttpSession session = req.getSession(true);
            session.setAttribute("user", user);
            session.setMaxInactiveInterval(60 * 60);

            Cart sessionCart = (Cart) session.getAttribute("cart");
            Cart finalCart = cartService.getCartByUserId(user.getUserId());

            RequestChannel requestChannel = (RequestChannel) req.getServletContext().getAttribute("requestChannel");
            if (sessionCart != null && !sessionCart.isEmpty()) {
                List<CartItem> guestItems = sessionCart.getCartItems();

                for (CartItem item : guestItems) {
                    finalCart.addItem(item);
                }

                if (requestChannel != null) {
                    CartMergeRequest mergeRequest = new CartMergeRequest(user.getUserId(), guestItems, cartService);
                    try {
                        requestChannel.addRequest(mergeRequest);
                    } catch (InterruptedException ex) {
                        Thread.currentThread().interrupt();
                        log.error("장바구니 병합 요청 중 인터럽트 발생: {}", user.getUserId());
                    }

                }
            }
            session.setAttribute("cart", finalCart);
            return "redirect:/index.do";

        } catch (UserNotFoundException e) {
            req.setAttribute("loginFail", true);
            req.setAttribute("errorMessage", e.getMessage());
            return "shop/login/login_form";
        }
    }
}
