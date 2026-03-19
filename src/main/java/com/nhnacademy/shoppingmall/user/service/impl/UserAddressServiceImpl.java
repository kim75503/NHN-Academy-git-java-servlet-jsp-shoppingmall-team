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
        validateUserAddress(userAddress);
        userAddressRepository.save(userAddress);
    }

    @Transactional
    @Override
    public void modifyAddress(UserAddress userAddress) {
        validateUserAddress(userAddress);
        if (Objects.isNull(userAddress.getAddressId()) || userAddress.getAddressId() < 1) {
            throw new IllegalArgumentException("유효하지 않은 주소 ID입니다.");
        }
        if (userAddressRepository.findById(userAddress.getAddressId()).isEmpty()) {
            throw new UserAddressNotFountException(userAddress.getAddressId());
        }
        userAddressRepository.update(userAddress);
    }

    @Transactional
    @Override
    public void removeAddress(Long addressId) {
        validateAddressId(addressId);
        userAddressRepository.deleteByAddressId(addressId);
    }

    @Transactional(readOnly = true)
    @Override
    public List<UserAddress> getUserAddresses(String userId) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("사용자 ID는 필수입니다.");
        }
        return userAddressRepository.findAllByUserId(userId);
    }

    @Transactional(readOnly = true)
    @Override
    public UserAddress getAddress(Long addressId) {
        validateAddressId(addressId);
        return userAddressRepository.findById(addressId)
                .orElseThrow(() -> new UserAddressNotFountException(addressId));
    }

    private void validateUserAddress(UserAddress userAddress) {
        if (Objects.isNull(userAddress)) {
            throw new IllegalArgumentException("주소 정보는 필수입니다.");
        }
        if (userAddress.getUserId() == null || userAddress.getUserId().isBlank()) {
            throw new IllegalArgumentException("사용자 ID는 필수입니다.");
        }
        if (userAddress.getAddressDetail() == null || userAddress.getAddressDetail().isBlank()) {
            throw new IllegalArgumentException("주소 상세 내용은 필수입니다.");
        }
    }

    private void validateAddressId(Long addressId) {
        if (Objects.isNull(addressId) || addressId < 1) {
            throw new IllegalArgumentException("유효하지 않은 주소 ID입니다.");
        }
    }
}