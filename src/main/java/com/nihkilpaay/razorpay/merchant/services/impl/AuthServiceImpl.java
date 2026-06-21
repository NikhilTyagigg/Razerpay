package com.nihkilpaay.razorpay.merchant.services.impl;

import com.nihkilpaay.razorpay.common.enums.MerchantStatus;
import com.nihkilpaay.razorpay.common.enums.UserRole;
import com.nihkilpaay.razorpay.common.exception.DuplicateResourceException;
import com.nihkilpaay.razorpay.merchant.dto.request.MerchantSignupRequest;
import com.nihkilpaay.razorpay.merchant.dto.response.MerchantResponse;
import com.nihkilpaay.razorpay.merchant.entity.AppUser;
import com.nihkilpaay.razorpay.merchant.entity.Merchant;
import com.nihkilpaay.razorpay.merchant.mapper.MerchantMapper;
import com.nihkilpaay.razorpay.merchant.repository.AppUserRepository;
import com.nihkilpaay.razorpay.merchant.repository.MerchantRepository;
import com.nihkilpaay.razorpay.merchant.services.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {
    private final AppUserRepository appUserRepository;
    private final MerchantRepository merchantRepository;
    private final MerchantMapper merchantMapper;

    @Override
    @Transactional
    public  MerchantResponse signup(MerchantSignupRequest request) {
        if(merchantRepository.existsByEmail(request.email()))
        {
            throw new DuplicateResourceException("DUPLICATE_MERCHANT",
                    "Merchant with Email already exists: "+request.email());
        }
        Merchant merchant=merchantMapper.toEntityFromSignUpRequest(request);
        merchant.setStatus(MerchantStatus.PENDING_KYC);
        merchant=merchantRepository.save(merchant);
        AppUser appUser=AppUser.builder()
                .email(request.email())
                .passwordHash(request.password())
                .merchant(merchant)
                .role(UserRole.Owner)
                .build();
        appUserRepository.save(appUser);

        return merchantMapper.toResponse(merchant);
    }
}
