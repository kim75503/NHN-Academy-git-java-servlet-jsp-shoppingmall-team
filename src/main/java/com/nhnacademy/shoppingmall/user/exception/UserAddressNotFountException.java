package com.nhnacademy.shoppingmall.user.exception;

public class UserAddressNotFountException extends RuntimeException{
    public UserAddressNotFountException(Long addressId){
        super(String.format("user address already exist:%d",addressId));
    }
}
