package com.nihkilpaay.razorpay.payment.entity;

import com.nihkilpaay.razorpay.common.entity.BaseEntity;
import com.nihkilpaay.razorpay.common.entity.Money;
import com.nihkilpaay.razorpay.common.enums.PaymentMethod;
import com.nihkilpaay.razorpay.common.enums.PaymentStatus;
import com.nihkilpaay.razorpay.common.enums.RefundStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "payment",indexes = {
        @Index(name = "idx_payment_merchant_id",columnList = "merchant_id"),
        @Index(name = "idx_payment_order_id",columnList = "order_id")
})
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Payment extends BaseEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;
    @ManyToOne
    @JoinColumn(name = "order_id")//check kr bhai isko
    private OrderRecord order;
    @Column(nullable = false)
    private UUID merchantId;
    @Embedded
    private Money amount;
    @Column(nullable = false)
    private String idempotencyKey;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod method;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name="method_details",columnDefinition = "jsonb")
    private Map<String,Object> methodDetails;
    @Column(length = 100)
    private String bankReference;
    @Column(length = 100)
    private String errorCode;
    @Column(length = 100)
    private String errorDescription;
    private LocalDateTime authorizedAt;
    private LocalDateTime capturedAt;
    private LocalDateTime failedAt;
    private LocalDateTime refundedAt;
    private LocalDateTime setteledAt;

}
