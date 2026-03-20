package com.nhnacademy.shoppingmall.user.service;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.user.domain.User;

public interface UserService {

    User getUser(String userId);

    void saveUser(User user, RequestChannel requestChannel);

    void updateUser(User user);

    void deleteUser(String userId);

    User doLogin(String userId, String userPassword, Cart guestCart, RequestChannel requestChannel);

    void doLogout(User user, Cart sessionCart, RequestChannel requestChannel);

    Page<User> getAllUsers(User.Auth auth, String userId, int page, int pageSize);

    int getAllUserCount();

}
