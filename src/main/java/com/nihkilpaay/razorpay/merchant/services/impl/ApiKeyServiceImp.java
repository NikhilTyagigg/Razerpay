package com.nihkilpaay.razorpay.merchant.services.impl;

import com.nihkilpaay.razorpay.common.exception.ResourceNotFoundException;
import com.nihkilpaay.razorpay.common.util.RandomizerUtil;
import com.nihkilpaay.razorpay.merchant.dto.request.CreateApiKeyRequest;
import com.nihkilpaay.razorpay.merchant.dto.response.ApiKeyCreateResponse;
import com.nihkilpaay.razorpay.merchant.dto.response.ApiKeyResponse;
import com.nihkilpaay.razorpay.merchant.entity.ApiKey;
import com.nihkilpaay.razorpay.merchant.entity.Merchant;
import com.nihkilpaay.razorpay.merchant.repository.ApiKeyRepository;
import com.nihkilpaay.razorpay.merchant.repository.MerchantRepository;
import com.nihkilpaay.razorpay.merchant.services.ApiKeyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
@Service
@RequiredArgsConstructor
@Slf4j
public class ApiKeyServiceImp implements ApiKeyService {
    private final MerchantRepository  merchantRepository;
    private final ApiKeyRepository apiKeyRepository;
    @Override
    public ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request) {
        Merchant merchant=merchantRepository.findById(merchantId)
                .orElseThrow(()->new ResourceNotFoundException("Merchant",merchantId));
        String keyId="rzo_"+request.environment().name().toUpperCase()+ RandomizerUtil.randomBase64(24);
        String rawSecret=RandomizerUtil.randomBase64(40);

        ApiKey apiKey= ApiKey.builder()
                .merchant(merchant)
                .KeyId(keyId)
                .KeySecretHash(rawSecret)
                .environment(request.environment())
                .build();
        apiKey = apiKeyRepository.save(apiKey);
        return new ApiKeyCreateResponse(apiKey.getId(),keyId,rawSecret,request.environment());
    }
    @Override
    public List<ApiKeyResponse> listBYMerchant(UUID merchantId)
    {
        return apiKeyRepository.findByMerchant_Id(merchantId).stream()
                .map(apiKey -> new ApiKeyResponse(apiKey.getId(),apiKey.getKeyId(),apiKey.getEnvironment(),apiKey.isEnabled(),apiKey.getLastUsedAt(),null))
                .toList();
    }
}
