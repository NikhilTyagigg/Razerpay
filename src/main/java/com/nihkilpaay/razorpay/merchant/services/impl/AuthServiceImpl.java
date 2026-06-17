package com.nihkilpaay.razorpay.merchant.services.impl;

import com.nihkilpaay.razorpay.common.enums.MerchantStatus;
import com.nihkilpaay.razorpay.common.enums.UserRole;
import com.nihkilpaay.razorpay.common.exception.DuplicateResourceException;
import com.nihkilpaay.razorpay.merchant.dto.request.MerchantSignupRequest;
import com.nihkilpaay.razorpay.merchant.dto.response.MerchantResponse;
import com.nihkilpaay.razorpay.merchant.entity.AppUser;
import com.nihkilpaay.razorpay.merchant.entity.Merchant;
import com.nihkilpaay.razorpay.merchant.repository.AppUserRepository;
import com.nihkilpaay.razorpay.merchant.repository.MerchantRepository;
import com.nihkilpaay.razorpay.merchant.services.AuthService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {
    private final AppUserRepository appUserRepository;
    private final MerchantRepository merchantRepository;

    @Override
    @Transactional
    public  MerchantResponse signup(MerchantSignupRequest request) {
        if(merchantRepository.existsByEmail(request.email()))
        {
            throw new DuplicateResourceException("DUPLICATE_MERCHANT",
                    "Merchant with Email already exists: "+request.email());
        }
        Merchant merchant = Merchant.builder().
         businessName(request.businessName())
                .businessType(request.businessType())
                .name(request.name())
                .email(request.email())
                .status(MerchantStatus.PENDING_KYC)
                .build();
        merchant=merchantRepository.save(merchant);
        AppUser appUser=AppUser.builder()
                .email(request.email())
                .passwordHash(request.password())
                .merchant(merchant)
                .role(UserRole.Owner)
                .build();
        appUserRepository.save(appUser);

        return new MerchantResponse(merchant.getId(),
                merchant.getName(),
                merchant.getEmail(),
                merchant.getBusinessName(),
                merchant.getBusinessType(),
                merchant.getStatus());
    }
}
