package com.nhnacademy.shoppingmall.point.repository;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;

public interface PointHistoryRepository {
    int save(PointHistory history);
    Page<PointHistory> findAllByUserId(String userId, int page, int pageSize);
}