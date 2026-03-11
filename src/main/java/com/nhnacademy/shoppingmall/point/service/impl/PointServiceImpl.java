package com.nhnacademy.shoppingmall.point.service.impl;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.repository.PointHistoryRepository;
import com.nhnacademy.shoppingmall.point.service.PointService;
import com.nhnacademy.shoppingmall.user.repository.UserRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class PointServiceImpl implements PointService {
    private final PointHistoryRepository pointHistoryRepository;
    private final UserRepository userRepository;
    @Override
    public void addPoint(String userId, int amount, String description) {
        PointHistory history = PointHistory.builder()
                .userId(userId)
                .amount(amount)
                .description(description)
                .createdAt(LocalDateTime.now())
                .build();

        pointHistoryRepository.save(history);
        userRepository.updatePoint(userId, amount);
    }

    @Override
    public Page<PointHistory> getPointHistories(String userId, int page, int pageSize) {
        return pointHistoryRepository.findAllByUserId(userId, page, pageSize);
    }
}
