package com.nhnacademy.shoppingmall.check.user.service.impl;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.common.event.UserEventPublisher;
import com.nhnacademy.shoppingmall.common.event.SignUpSuccessEvent;
import com.nhnacademy.shoppingmall.common.event.LoginSuccessEvent;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.exception.UserAlreadyExistsException;
import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
import com.nhnacademy.shoppingmall.user.repository.UserRepository;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;

@Slf4j
@ExtendWith(MockitoExtension.class)
class   UserServiceImplTest {

    @Mock
    UserRepository userRepository;

    @Mock
    UserEventPublisher userEventPublisher;

    @Mock
    RequestChannel requestChannel;

    @Mock
    Cart cart;

    UserService userService;
    User testUser;

    @BeforeEach
    void setUp() {
        userService = new UserServiceImpl(userRepository, userEventPublisher);
        testUser = new User("nhnacademy-test-user", "nhn아카데미", "nhnacademy-test-password", "19900505",
                User.Auth.ROLE_USER, 100_0000, LocalDateTime.now(), LocalDateTime.now());
    }

    @Test
    @DisplayName("getUser")
    void getUser() {
        Mockito.when(userRepository.findById(anyString())).thenReturn(Optional.of(testUser));
        userService.getUser(testUser.getUserId());
        Mockito.verify(userRepository, Mockito.times(1)).findById(anyString());
    }

    @Test
    @DisplayName("getUser - user not found -> return null")
    void getUser_not_found() {
        Mockito.when(userRepository.findById(anyString())).thenReturn(Optional.empty());
        User user = userService.getUser(testUser.getUserId());
        Assertions.assertNull(user);
    }

    @Test
    @DisplayName("save user - 성공 및 이벤트 발행 확인")
    void saveUser() {
        Mockito.when(userRepository.countByUserId(anyString())).thenReturn(0);

        userService.saveUser(testUser, requestChannel);

        Mockito.verify(userRepository, Mockito.times(1)).countByUserId(anyString());
        Mockito.verify(userRepository, Mockito.times(1)).save(any());
        Mockito.verify(userEventPublisher, Mockito.times(1)).publish(any(SignUpSuccessEvent.class));
    }

    @Test
    @DisplayName("save user - aready exist user")
    void saveUser_exist() {
        Mockito.when(userRepository.countByUserId(anyString())).thenReturn(1);
        Assertions.assertThrows(UserAlreadyExistsException.class, () -> userService.saveUser(testUser, requestChannel));
    }

    @Test
    @DisplayName("update user")
    void updateUser() {
        Mockito.when(userRepository.countByUserId(anyString())).thenReturn(1);
        userService.updateUser(testUser);
        Mockito.verify(userRepository, Mockito.times(1)).update(any());
        Mockito.verify(userRepository, Mockito.times(1)).countByUserId(anyString());
    }

    @Test
    @DisplayName("delete user")
    void deleteUser() {
        Mockito.when(userRepository.countByUserId(anyString())).thenReturn(1);
        userService.deleteUser(testUser.getUserId());
        Mockito.verify(userRepository, Mockito.times(1)).deleteByUserId(anyString());
        Mockito.verify(userRepository, Mockito.times(1)).countByUserId(anyString());
    }

    @Test
    @DisplayName("login - success 및 이벤트 발행 확인")
    void doLogin() {
        Mockito.when(userRepository.findByUserIdAndUserPassword(anyString(), anyString())).thenReturn(Optional.ofNullable(testUser));

        User user = userService.doLogin(testUser.getUserId(), testUser.getUserPassword(), cart, requestChannel);

        Assertions.assertEquals(testUser, user);
        Mockito.verify(userRepository, Mockito.times(1)).findByUserIdAndUserPassword(anyString(), anyString());
        Mockito.verify(userRepository, Mockito.times(1)).updateLatestLoginAtByUserId(anyString(), any());

        Mockito.verify(userEventPublisher, Mockito.times(1)).publish(any(LoginSuccessEvent.class));
    }

    @Test
    @DisplayName("login fail")
    void doLogin_fail() {
        Mockito.when(userRepository.findByUserIdAndUserPassword(anyString(), anyString())).thenReturn(Optional.empty());
        Assertions.assertThrows(UserNotFoundException.class, () ->
                userService.doLogin(testUser.getUserId(), testUser.getUserPassword(), cart, requestChannel));
    }
}