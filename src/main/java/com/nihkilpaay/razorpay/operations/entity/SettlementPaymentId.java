package com.nihkilpaay.razorpay.operations.entity;

import com.nihkilpaay.razorpay.common.entity.BaseEntity;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

import java.util.UUID;

@Embeddable
public class SettlementPaymentId extends BaseEntity {

    private UUID settlementId;

    private UUID paymentId;
}
