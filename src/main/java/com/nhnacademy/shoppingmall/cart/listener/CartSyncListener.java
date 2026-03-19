package com.nhnacademy.shoppingmall.cart.listener;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.cart.service.CartService;
import com.nhnacademy.shoppingmall.common.event.LoginSuccessEvent;
import com.nhnacademy.shoppingmall.common.event.LogoutSuccessEvent;
import com.nhnacademy.shoppingmall.common.event.UserEvent;
import com.nhnacademy.shoppingmall.common.event.UserEventListener;
import com.nhnacademy.shoppingmall.thread.request.impl.CartMergeRequest;
import com.nhnacademy.shoppingmall.thread.request.impl.CartSyncRequest;
import com.nhnacademy.shoppingmall.user.domain.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class CartSyncListener implements UserEventListener {
    private final CartService cartService;

    @Override
    public void handle(UserEvent event) {
        if (event instanceof LogoutSuccessEvent logoutEvent) {
            handleCartSync(logoutEvent);
        }

        else if (event instanceof LoginSuccessEvent loginEvent) {
            handleCartMerge(loginEvent);
        }
    }

    private void handleCartSync(LogoutSuccessEvent event) {
        User user = event.getUser();
        Cart cart = event.getCart();

        if (user != null && cart != null) {
            try {
                CartSyncRequest syncRequest = new CartSyncRequest(
                        user.getUserId(),
                        cart.getCartItems(),
                        cartService
                );
                log.debug("이벤트 리스너: 사용자 [{}]의 장바구니 동기화 요청을 등록했습니다.", user.getUserId());
                event.getRequestChannel().addRequest(syncRequest);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.error("장바구니 동기화 중 오류 발생", e);
            }
        }
    }

    private void handleCartMerge(LoginSuccessEvent event) {
        User user = event.getUser();
        Cart cart = event.getCart();

        if (user != null && cart != null && !cart.isEmpty()) {
            try {
                CartMergeRequest mergeRequest = new CartMergeRequest(
                        user.getUserId(),
                        cart.getCartItems(),
                        cartService
                );
                event.getRequestChannel().addRequest(mergeRequest);
                log.debug("이벤트 리스너: 사용자 [{}]의 장바구니 병합 요청을 등록했습니다.", user.getUserId());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}