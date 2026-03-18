package com.nhnacademy.shoppingmall.point.listener;

import com.nhnacademy.shoppingmall.common.event.LoginSuccessEvent;
import com.nhnacademy.shoppingmall.common.event.SignUpSuccessEvent;
import com.nhnacademy.shoppingmall.common.event.UserEvent;
import com.nhnacademy.shoppingmall.common.event.UserEventListener;
import com.nhnacademy.shoppingmall.point.service.PointService;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.thread.request.impl.PointChannelRequest;
import com.nhnacademy.shoppingmall.user.domain.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class UserPointRewardListener implements UserEventListener {
    private final PointService pointService;

    @Override
    public void handle(UserEvent event) {
        User user = event.getUser();
        RequestChannel channel = event.getRequestChannel();

        try {
            if (event instanceof SignUpSuccessEvent) {
                // 회원가입 웰컴 포인트 지급
                channel.addRequest(new PointChannelRequest(
                    user.getUserId(), 1000000, "회원가입 웰컴 포인트", pointService));
            } 
            else if (event instanceof LoginSuccessEvent && user.getFirstLoginToday()) {
                // 오늘의 첫 로그인 포인트 지급
                channel.addRequest(new PointChannelRequest(
                    user.getUserId(), 10000, "오늘의 첫 로그인 보너스", pointService));
                user.setUserPoint(user.getUserPoint() + 10000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("사용자 포인트 이벤트 처리 중 오류: {}", user.getUserId());
        }
    }
}