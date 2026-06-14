package com.nihkilpaay.razorpay.payment.entity;

import com.nihkilpaay.razorpay.common.entity.Money;
import com.nihkilpaay.razorpay.common.enums.PaymentMethod;
import com.nihkilpaay.razorpay.common.enums.RefundStatus;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;
    @ManyToOne
    @JoinColumn(name = "order_id")//check kr bhai isko
    private OrderRecord order;
    private Money amount;
    private String idempotencyKey;
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

}
