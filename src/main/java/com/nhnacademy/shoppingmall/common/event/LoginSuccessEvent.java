package com.nhnacademy.shoppingmall.common.event;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.user.domain.User;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class LoginSuccessEvent implements UserEvent{
    private final User user;
    private final Cart cart;
    private final RequestChannel requestChannel;
}
