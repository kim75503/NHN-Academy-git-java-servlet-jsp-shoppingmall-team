package com.nhnacademy.shoppingmall.point.service.impl;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.exception.InsufficientPointException;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.repository.PointHistoryRepository;
import com.nhnacademy.shoppingmall.point.service.PointService;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
import com.nhnacademy.shoppingmall.user.repository.UserRepository;
import java.time.LocalDateTime;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PointServiceImpl implements PointService {
    private final PointHistoryRepository pointHistoryRepository;
    private final UserRepository userRepository;

    @Transactional
    @Override
    public void addPoint(String userId, int amount, String description) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("사용자 ID는 필수입니다.");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("포인트 설명은 필수입니다.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        if (amount < 0 && (user.getUserPoint() + amount) < 0) {
            throw new InsufficientPointException(user.getUserPoint(), amount);
        }

        PointHistory history = PointHistory.builder()
                .userId(userId)
                .amount(amount)
                .description(description)
                .createdAt(LocalDateTime.now())
                .build();

        pointHistoryRepository.save(history);
        userRepository.updatePoint(userId, amount);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<PointHistory> getPointHistories(String userId, int page, int pageSize) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("사용자 ID는 필수입니다.");
        }
        if (page < 1) throw new IllegalArgumentException("페이지는 1 이상이어야 합니다.");
        if (pageSize < 1) throw new IllegalArgumentException("페이지 크기는 1 이상이어야 합니다.");

        return pointHistoryRepository.findAllByUserId(userId, page, pageSize);
    }
}