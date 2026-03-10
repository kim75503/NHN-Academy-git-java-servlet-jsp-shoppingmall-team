package com.nhnacademy.shoppingmall.user.exception;

public class UserAddressAlreadyExistsException extends RuntimeException{
    public UserAddressAlreadyExistsException(Long addressId){
        super(String.format("user address already exist:%d",addressId));
    }
}
