package com.nhnacademy.shoppingmall.user.service.impl;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.common.event.LoginSuccessEvent;
import com.nhnacademy.shoppingmall.common.event.LogoutSuccessEvent;
import com.nhnacademy.shoppingmall.common.event.SignUpSuccessEvent;
import com.nhnacademy.shoppingmall.common.event.UserEventPublisher;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.user.domain.User.Auth;
import com.nhnacademy.shoppingmall.user.exception.UserAlreadyExistsException;
import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.UserRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserEventPublisher publisher;

    @Transactional(readOnly = true)
    @Override
    public User getUser(String userId) {
        validateUserId(userId);
        return userRepository.findById(userId).orElse(null);
    }

    @Transactional
    @Override
    public void saveUser(User user, RequestChannel requestChannel) {
        validateUser(user);
        validateRequestChannel(requestChannel);

        if (userRepository.countByUserId(user.getUserId()) > 0) {
            throw new UserAlreadyExistsException("이미 존재하는 아이디 입니다.");
        }
        userRepository.save(user);
        publisher.publish(new SignUpSuccessEvent(user, requestChannel));
    }

    @Transactional
    @Override
    public void updateUser(User user) {
        validateUser(user);

        if (userRepository.countByUserId(user.getUserId()) == 0) {
            throw new UserNotFoundException("존재하지 않은 아이디 입니다.");
        }
        userRepository.update(user);
    }

    @Transactional
    @Override
    public void deleteUser(String userId) {
        validateUserId(userId);

        if (userRepository.countByUserId(userId) == 0) {
            throw new UserNotFoundException("존재하지 않은 아이디 입니다.");
        }
        userRepository.deleteByUserId(userId);
    }

    @Transactional
    @Override
    public User doLogin(String userId, String userPassword, Cart guestCart, RequestChannel requestChannel) {
        validateUserId(userId);
        if (userPassword == null || userPassword.isBlank()) {
            throw new IllegalArgumentException("비밀번호는 필수입니다.");
        }
        validateRequestChannel(requestChannel);

        User user = userRepository.findByUserIdAndUserPassword(userId, userPassword)
                .orElseThrow(() -> new UserNotFoundException("아이디 또는 비밀번호가 올바르지 않습니다."));

        LocalDate today = LocalDate.now();
        LocalDate lastLoginDate = (user.getLatestLoginAt() != null)
                ? user.getLatestLoginAt().toLocalDate() : LocalDate.MIN;

        if (today.isAfter(lastLoginDate)) {
            user.setFirstLoginToday(true);
        }

        publisher.publish(new LoginSuccessEvent(user, guestCart, requestChannel));
        userRepository.updateLatestLoginAtByUserId(userId, LocalDateTime.now());
        return user;
    }

    @Override
    @Transactional
    public void doLogout(User user, Cart sessionCart, RequestChannel requestChannel) {
        if (user == null) {
            throw new IllegalArgumentException("로그아웃할 사용자가 없습니다.");
        }
        validateRequestChannel(requestChannel);
        publisher.publish(new LogoutSuccessEvent(user, sessionCart, requestChannel));
    }

    @Transactional(readOnly = true)
    @Override
    public Page<User> getAllUsers(Auth auth, String userId,  int page, int pageSize) {
        if (page < 1) throw new IllegalArgumentException("페이지는 1 이상이어야 합니다.");
        if (pageSize < 1) throw new IllegalArgumentException("페이지 크기는 1 이상이어야 합니다.");
        return userRepository.findAll(auth, userId, page, pageSize);
    }

    @Transactional(readOnly = true)
    @Override
    public int getAllUserCount() {
        return userRepository.countByAllUser();
    }

    private void validateUserId(String userId) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("사용자 ID는 필수입니다.");
        }
    }

    private void validateUser(User user) {
        if (Objects.isNull(user)) {
            throw new IllegalArgumentException("사용자 정보는 필수입니다.");
        }
        validateUserId(user.getUserId());
        if (user.getUserName() == null || user.getUserName().isBlank()) {
            throw new IllegalArgumentException("사용자 이름은 필수입니다.");
        }
        if (user.getUserPassword() == null || user.getUserPassword().isBlank()) {
            throw new IllegalArgumentException("비밀번호는 필수입니다.");
        }
    }

    private void validateRequestChannel(RequestChannel requestChannel) {
        if (Objects.isNull(requestChannel)) {
            throw new IllegalArgumentException("RequestChannel은 필수입니다.");
        }
    }
}