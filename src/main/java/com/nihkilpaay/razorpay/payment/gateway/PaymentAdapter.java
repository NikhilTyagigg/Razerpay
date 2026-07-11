package com.nihkilpaay.razorpay.payment.gateway;

import com.nihkilpaay.razorpay.payment.dto.request.PaymentInitRequestDto;
import com.nihkilpaay.razorpay.payment.gateway.dto.PaymentRequest;
import com.nihkilpaay.razorpay.payment.gateway.dto.PaymentResult;

import java.util.UUID;

public interface PaymentAdapter {
    PaymentResult initiate(PaymentRequest request);

    PaymentResult capture(UUID paymentId);
}
