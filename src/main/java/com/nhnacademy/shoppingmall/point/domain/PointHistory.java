package com.nhnacademy.shoppingmall.point.domain;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PointHistory {
    private Integer historyId;
    private String userId;
    private Integer amount;      // 적립은 (+), 사용은 (-)
    private String description;  // ex) "회원가입 축하금", "상품 구매 적립"
    private LocalDateTime createdAt;
}