package com.nihkilpaay.razorpay.payment.dto.request;

import com.nihkilpaay.razorpay.common.enums.PaymentMethod;
import jakarta.validation.constraints.NotNull;

import java.util.Map;
import java.util.UUID;

public record PaymentInitRequestDto(
        @NotNull
        UUID orderId,

        @NotNull
        PaymentMethod method,

        Map<String,Object>methodDetails
) {
}
