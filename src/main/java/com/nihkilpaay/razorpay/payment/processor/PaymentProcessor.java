package com.nihkilpaay.razorpay.payment.processor;

import com.nihkilpaay.razorpay.payment.processor.dto.PaymentProcessorRequest;
import com.nihkilpaay.razorpay.payment.processor.dto.PaymentProcessorResponse;

public interface PaymentProcessor {

    PaymentProcessorResponse charge(PaymentProcessorRequest request);

}
