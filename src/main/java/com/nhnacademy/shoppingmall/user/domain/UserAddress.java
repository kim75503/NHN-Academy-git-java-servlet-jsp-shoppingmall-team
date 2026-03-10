package com.nhnacademy.shoppingmall.user.domain;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAddress {
    private Long addressId;
    private String userId;
    private String addressDetail;
}
