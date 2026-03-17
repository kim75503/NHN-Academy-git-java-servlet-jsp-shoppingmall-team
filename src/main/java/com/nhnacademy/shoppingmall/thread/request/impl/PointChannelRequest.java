package com.nhnacademy.shoppingmall.thread.request.impl;

import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.point.repository.impl.PointHistoryRepositoryImpl;
import com.nhnacademy.shoppingmall.point.service.PointService;
import com.nhnacademy.shoppingmall.point.service.impl.PointServiceImpl;
import com.nhnacademy.shoppingmall.thread.request.ChannelRequest;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import lombok.extern.slf4j.Slf4j;

import java.sql.SQLException;

@Slf4j

public class PointChannelRequest extends ChannelRequest {
    private final String userId;
    private final int amount;
    private final String description;
    private final PointService pointService;

    public PointChannelRequest(String userId, int amount, String description, PointService pointService) {
        super();
        this.userId = userId;
        this.amount = amount;
        this.description = description;
        this.pointService = pointService;
    }
    @Override
    public void execute() throws SQLException {
        //todo#14-5 포인트 적립구현, connection은 point적립이 완료되면 반납합니다.
        try {
            pointService.addPoint(userId, amount, description);
            log.debug("비동기 포인트 적립 완료: 사용자={}, 금액={}, 사유={}", userId, amount, description);
        } catch (Exception e) {
            log.error("비동기 포인트 적립 중 오류 발생: {}", userId, e);
            throw e;
        }
    }
}
