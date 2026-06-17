package com.nihkilpaay.razorpay.merchant.dto.response;

import com.nihkilpaay.razorpay.common.enums.Environment;

import java.util.UUID;

public record ApiKeyCreateResponse(
       UUID id,
       String keyID,
       String keySecret,
       Environment environment
) {
}
