package com.nihkilpaay.razorpay.merchant.entity;

import com.nihkilpaay.razorpay.common.entity.BaseEntity;
import com.nihkilpaay.razorpay.common.enums.Environment;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name="api_key",indexes = {
        @Index(name = "idx_api_key_merchant_env",columnList = "merchant_id,environment,enabled")
})
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiKey extends BaseEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;
    @ManyToOne(fetch = FetchType.LAZY)
    private Merchant merchant;
    @Column(nullable = false,length = 200,unique = true)
    private String KeyId;
    @Column(nullable = false,length = 200)
    private String KeySecretHash;
    @Column(length = 200)
    private String previousKeySecretHash;
    @Column(length = 100)
    private Environment environment;
    @Column(nullable = false)
    @Builder.Default
    private boolean enabled=true;

    private java.time.LocalDateTime lastUsedAt;
    private java.time.LocalDateTime rotatedAt;
    private java.time.LocalDateTime gracePeriodExpiresAt;


}
