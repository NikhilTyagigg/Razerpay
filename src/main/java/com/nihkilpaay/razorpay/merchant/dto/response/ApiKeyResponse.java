package com.nihkilpaay.razorpay.merchant.dto.response;

import com.nihkilpaay.razorpay.common.enums.Environment;

import java.util.UUID;

public record ApiKeyResponse(
        UUID id,
        String keyId,
        Environment environment

) {
}
