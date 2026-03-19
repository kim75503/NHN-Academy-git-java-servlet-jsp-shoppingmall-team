package com.nhnacademy.shoppingmall.user.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAddress {

    @Positive(message = "주소 ID는 양수여야 합니다.")
    private Long addressId;

    @NotBlank(message = "사용자 ID는 필수입니다.")
    private String userId;

    @NotBlank(message = "주소 상세 내용은 필수입니다.")
    @Size(max = 255, message = "주소는 255자 이하여야 합니다.")
    private String addressDetail;
}