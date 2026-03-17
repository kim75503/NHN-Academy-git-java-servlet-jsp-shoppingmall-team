package com.nhnacademy.shoppingmall.common.event;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.user.domain.User;

public interface UserEvent {
    User getUser();
    RequestChannel getRequestChannel();
}