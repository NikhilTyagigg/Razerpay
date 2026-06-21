package com.nihkilpaay.razorpay.payment.dto.response;

import com.nihkilpaay.razorpay.common.entity.Money;
import com.nihkilpaay.razorpay.common.enums.OrderStatus;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public record OrderResponse(
        UUID id,
        UUID merchantId,
        String receipt,
        Money amount,
        OrderStatus status,
        Integer attempts,
        Map<String,Object> notes,
        LocalDateTime createdAt
) {
}
