package com.nhnacademy.shoppingmall.point.service;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;

public interface PointService {
    void addPoint(String userId, int amount, String description);
    Page<PointHistory> getPointHistories(String userId, int page, int pageSize);
}
