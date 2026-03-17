package com.nhnacademy.shoppingmall.common.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class OrderNumberUtil {
    private OrderNumberUtil() {
        throw new IllegalArgumentException("Utility Class");
    }

    public static String generateOrderNumber() {
        String datePart = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String uniquePart = UUID.randomUUID().toString().substring(0, 8);

        return String.format("%s-%s", datePart, uniquePart);
    }
}
