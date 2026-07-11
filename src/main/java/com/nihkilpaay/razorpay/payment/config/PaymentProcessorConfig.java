package com.nihkilpaay.razorpay.payment.config;

import com.nihkilpaay.razorpay.common.enums.PaymentMethod;
import com.nihkilpaay.razorpay.payment.processor.PaymentProcessor;
import com.nihkilpaay.razorpay.payment.processor.strategy.UpiPaymentProcessor;
import com.nihkilpaay.razorpay.payment.processor.strategy.NetBankingPaymentProcessor;
import com.nihkilpaay.razorpay.payment.processor.strategy.CardPaymentProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class PaymentProcessorConfig {

    @Bean
    public Map<PaymentMethod, PaymentProcessor> paymentProcessorMap() {
        return Map.of(
                PaymentMethod.CARD, new CardPaymentProcessor(),
                PaymentMethod.NETBANKING, new NetBankingPaymentProcessor(),
                PaymentMethod.UPI, new UpiPaymentProcessor()
        );
    }
}
