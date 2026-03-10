package com.nhnacademy.shoppingmall.user.repository;

import com.nhnacademy.shoppingmall.user.domain.UserAddress;
import java.util.List;
import java.util.Optional;

public interface UserAddressRepository {
    int save(UserAddress userAddress);
    int update(UserAddress userAddress);
    int deleteByAddressId(Long addressId);
    List<UserAddress> findAllByUserId(String userId);
    Optional<UserAddress> findById(Long addressId);
}