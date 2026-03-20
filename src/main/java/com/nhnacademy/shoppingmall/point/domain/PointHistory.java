package com.nhnacademy.shoppingmall.point.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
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

    @NotBlank(message = "사용자 ID는 필수입니다.")
    private String userId;

    @NotNull(message = "포인트 금액은 필수입니다.")
    private Integer amount; // 적립은 (+), 사용은 (-)

    @NotBlank(message = "포인트 설명은 필수입니다.")
    private String description;

    @NotNull(message = "생성 일시는 필수입니다.")
    @PastOrPresent(message = "생성 일시는 현재 또는 과거여야 합니다.")
    private LocalDateTime createdAt;
}