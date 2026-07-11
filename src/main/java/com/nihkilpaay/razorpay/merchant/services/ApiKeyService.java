package com.nihkilpaay.razorpay.merchant.services;


import com.nihkilpaay.razorpay.merchant.dto.request.CreateApiKeyRequest;
import com.nihkilpaay.razorpay.merchant.dto.response.ApiKeyCreateResponse;
import com.nihkilpaay.razorpay.merchant.dto.response.ApiKeyResponse;

import java.util.List;
import java.util.UUID;

public interface ApiKeyService {
    ApiKeyCreateResponse create(UUID merchantId,CreateApiKeyRequest request);
    List<ApiKeyResponse> listBYMerchant(UUID merchantId);

    void revoke(UUID merchantId, UUID keyId);

    ApiKeyCreateResponse rotate(UUID merchantId, UUID keyId);
}
