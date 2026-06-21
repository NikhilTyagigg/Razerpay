package com.nihkilpaay.razorpay.merchant.services.impl;

import com.nihkilpaay.razorpay.common.exception.ResourceNotFoundException;
import com.nihkilpaay.razorpay.common.util.RandomizerUtil;
import com.nihkilpaay.razorpay.merchant.dto.request.CreateApiKeyRequest;
import com.nihkilpaay.razorpay.merchant.dto.response.ApiKeyCreateResponse;
import com.nihkilpaay.razorpay.merchant.dto.response.ApiKeyResponse;
import com.nihkilpaay.razorpay.merchant.entity.ApiKey;
import com.nihkilpaay.razorpay.merchant.entity.Merchant;
import com.nihkilpaay.razorpay.merchant.mapper.ApiKeyMapper;
import com.nihkilpaay.razorpay.merchant.repository.ApiKeyRepository;
import com.nihkilpaay.razorpay.merchant.repository.MerchantRepository;
import com.nihkilpaay.razorpay.merchant.services.ApiKeyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class ApiKeyServiceImp implements ApiKeyService {
    private final MerchantRepository  merchantRepository;
    private final ApiKeyRepository apiKeyRepository;
    private final ApiKeyMapper apiKeyMapper;
    @Override
    @Transactional
    public ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request) {
        Merchant merchant=merchantRepository.findById(merchantId)
                .orElseThrow(()->new ResourceNotFoundException("Merchant",merchantId));
        String keyId = String.format(
                "rzo_%s_%s",
                request.environment().name().toLowerCase(),
                UUID.randomUUID().toString().replace("-", "").substring(0, 20)
        );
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
    public List<ApiKeyResponse>listBYMerchant(UUID merchantId)
    {
        return apiKeyMapper.toApiKeyResponseList(apiKeyRepository.findByMerchant_Id(merchantId));
    }

    @Override
    @Transactional
    public void revoke(UUID merchantId, UUID keyId) {
        ApiKey key=apiKeyRepository.findById(keyId)
                        .filter(k->k.getMerchant().getId().equals(merchantId))
                                .orElseThrow(()->new ResourceNotFoundException("API Key",keyId));
        key.setEnabled(false);
    }

    @Override
    @Transactional
    public @Nullable ApiKeyCreateResponse rotate(UUID merchantId, UUID keyId) {
        ApiKey key=apiKeyRepository.findById(keyId)
                .filter(k->k.getMerchant().getId().equals(merchantId))
                .orElseThrow(()->new ResourceNotFoundException("API Key",keyId));
        if(!key.isEnabled())
        {
            throw new ResourceNotFoundException("API Key",keyId);
        }
        String newrawSecret=RandomizerUtil.randomBase64(40);
        key.setPreviousKeySecretHash(key.getKeySecretHash());
        key.setKeySecretHash(newrawSecret);
        key.setRotatedAt(java.time.LocalDateTime.now());
        key.setGracePeriodExpiresAt(java.time.LocalDateTime.now().plusDays(7));
        apiKeyRepository.save(key);
        return new ApiKeyCreateResponse(key.getId(),key.getKeyId(),newrawSecret,key.getEnvironment());
    }
}
