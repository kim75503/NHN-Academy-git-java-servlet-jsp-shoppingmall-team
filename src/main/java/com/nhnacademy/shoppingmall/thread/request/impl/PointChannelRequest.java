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
    private final PointService pointService = new PointServiceImpl(new PointHistoryRepositoryImpl(), new UserRepositoryImpl());

    public PointChannelRequest(String userId, int amount, String description) {
        super();
        this.userId = userId;
        this.amount = amount;
        this.description = description;
    }
    @Override
    public void execute() throws SQLException {
        DbConnectionThreadLocal.initialize();
        //todo#14-5 포인트 적립구현, connection은 point적립이 완료되면 반납합니다.
        log.debug("pointChannel execute");
        try {
            log.debug("비동기 포인트 처리 시작 - 유저: {}, 금액: {}", userId, amount);

            pointService.addPoint(userId, amount, description);

        } catch (Exception e) {
            log.error("포인트 적립 중 에러 발생: {}", e.getMessage());
            DbConnectionThreadLocal.setSqlError(true);
        } finally {
            DbConnectionThreadLocal.reset();
            log.debug("비동기 포인트 처리 완료 및 커넥션 반납");
        }
    }
}
