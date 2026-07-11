package com.nihkilpaay.razorpay.payment.service;

import com.nihkilpaay.razorpay.payment.dto.request.PaymentInitRequestDto;
import com.nihkilpaay.razorpay.payment.dto.response.PaymentResponse;
import com.nihkilpaay.razorpay.payment.entity.Payment;

import java.util.UUID;

public interface PaymentService {

    PaymentResponse initiate(UUID merchantId, PaymentInitRequestDto request);
    PaymentResponse capture(UUID merchantId, UUID paymentId);


}
