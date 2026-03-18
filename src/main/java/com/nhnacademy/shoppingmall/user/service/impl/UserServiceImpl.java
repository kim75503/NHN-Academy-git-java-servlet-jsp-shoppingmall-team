package com.nhnacademy.shoppingmall.user.service.impl;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.common.event.LoginSuccessEvent;
import com.nhnacademy.shoppingmall.common.event.LogoutSuccessEvent;
import com.nhnacademy.shoppingmall.common.event.SignUpSuccessEvent;
import com.nhnacademy.shoppingmall.common.event.UserEventPublisher;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.user.exception.UserAlreadyExistsException;
import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.UserRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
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
    public User getUser(String userId){
        //todo#4-1 회원조회
        return userRepository.findById(userId).orElse(null);

    }

    @Transactional
    @Override
    public void saveUser(User user, RequestChannel requestChannel) {
        //todo#4-2 회원등록
        if(userRepository.countByUserId(user.getUserId())> 0){
            throw new UserAlreadyExistsException("이미 존재하는 아이디 입니다.");
        }
        userRepository.save(user);
        publisher.publish(new SignUpSuccessEvent(user, requestChannel));
    }

    @Transactional
    @Override
    public void updateUser(User user) {
        //todo#4-3 회원수정
        if(userRepository.countByUserId(user.getUserId()) == 0){
            throw new UserNotFoundException("존재하지 않은 아이디 입니다.");
        }
        userRepository.update(user);
    }

    @Transactional
    @Override
    public void deleteUser(String userId) {
        //todo#4-4 회원삭제
        if(userRepository.countByUserId(userId) == 0){
            throw new UserNotFoundException("존재하지 않은 아이디 입니다.");
        }
        userRepository.deleteByUserId(userId);
    }

    @Transactional
    @Override
    public User doLogin(String userId, String userPassword, Cart guestCart, RequestChannel requestChannel) {
        //todo#4-5 로그인 구현, userId, userPassword로 일치하는 회원 조회
        User user = userRepository.findByUserIdAndUserPassword(userId, userPassword)
                .orElseThrow(() -> new UserNotFoundException("아이디 또는 비밀번호가 올바르지 않습니다."));

        LocalDate today = LocalDate.now();
        LocalDate lastLoginDate = (user.getLatestLoginAt() != null) ? user.getLatestLoginAt().toLocalDate() : LocalDate.MIN;

        if(today.isAfter(lastLoginDate)) {
            user.setFirstLoginToday(true);
        }
        publisher.publish(new LoginSuccessEvent(user, guestCart, requestChannel));

        userRepository.updateLatestLoginAtByUserId(userId, LocalDateTime.now());
        return user;
    }

    @Override
    @Transactional
    public void doLogout(User user, Cart sessionCart, RequestChannel requestChannel) {
        if (user != null) {
            publisher.publish(new LogoutSuccessEvent(user, sessionCart, requestChannel));
        }
    }

    @Transactional(readOnly = true)
    @Override
    public Page<User> getAllUsers(int page, int pageSize) {
        return userRepository.findAll(page, pageSize);
    }

    @Transactional(readOnly = true)
    @Override
    public int getAllUserCount() {
        return userRepository.countByAllUser();
    }

}
