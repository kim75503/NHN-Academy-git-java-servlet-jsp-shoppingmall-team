package com.nhnacademy.shoppingmall.user.service;


import com.nhnacademy.shoppingmall.user.domain.UserAddress;
import java.util.List;

public interface UserAddressService {
    void registerAddress(UserAddress userAddress);
    void modifyAddress(UserAddress userAddress);
    void removeAddress(Long addressId);
    List<UserAddress> getUserAddresses(String userId);
    UserAddress getAddress(Long addressId);
}
