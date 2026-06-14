package com.nihkilpaay.razorpay.merchant.dto.request;

import com.nihkilpaay.razorpay.common.enums.BusinessType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MerchantSignupRequest(
        @NotNull
        String name,
        @Email
        @NotNull(message = "Email cannot be null")
        String email,
        @NotNull(message = "Password cannot be null")
        @Size(min = 8, message = "Password must be at least 8 characters long")
        String password,
        @Size(max= 50,message = "BusinessName cannot be more than 50 characters")
        String businessName,
        BusinessType businessType

) {

}
