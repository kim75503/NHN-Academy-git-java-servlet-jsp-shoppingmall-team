package com.nhnacademy.shoppingmall.user.service.impl;

import com.nhnacademy.shoppingmall.user.domain.UserAddress;
import com.nhnacademy.shoppingmall.user.exception.UserAddressNotFountException;
import com.nhnacademy.shoppingmall.user.repository.UserAddressRepository;
import com.nhnacademy.shoppingmall.user.service.UserAddressService;
import java.util.List;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserAddressServiceImpl implements UserAddressService {
    private final UserAddressRepository userAddressRepository;

    @Transactional
    @Override
    public void registerAddress(UserAddress userAddress) {
        if(Objects.isNull(userAddress)) {
            throw new IllegalArgumentException("userAddress is null");
        }
        userAddressRepository.save(userAddress);
    }

    @Transactional
    @Override
    public void modifyAddress(UserAddress userAddress) {
        if(Objects.isNull(userAddress)) {
            throw new IllegalArgumentException("userAddress is null");
        }
        if (userAddressRepository.findById(userAddress.getAddressId()).isEmpty()) {
            throw new UserAddressNotFountException(userAddress.getAddressId());
        }
        userAddressRepository.update(userAddress);
    }

    @Transactional
    @Override
    public void removeAddress(Long addressId) {
        if(Objects.isNull(addressId)) {
            throw new IllegalArgumentException("addressId is null");
        }
        userAddressRepository.deleteByAddressId(addressId);
    }

    @Transactional(readOnly = true)
    @Override
    public List<UserAddress> getUserAddresses(String userId) {
        return userAddressRepository.findAllByUserId(userId);
    }

    @Transactional(readOnly = true)
    @Override
    public UserAddress getAddress(Long addressId) {
        return userAddressRepository.findById(addressId)
                .orElseThrow(() -> new UserAddressNotFountException(addressId));
    }
}
