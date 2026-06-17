package com.nihkilpaay.razorpay.merchant.entity;

import com.nihkilpaay.razorpay.common.enums.Environment;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name="api_key")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiKey {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;
    @ManyToOne(fetch = FetchType.LAZY)

    private Merchant merchant;
    @Column(nullable = false,length = 200,unique = true)
    private String KeyId;
    @Column(nullable = false,length = 200)
    private String KeySecretHash;
    @Column(length = 100)
    private Environment environment;
    @Column(nullable = false)
    @Builder.Default
    private boolean enabled=true;

    private java.time.LocalDateTime lastUsedAt;
    private java.time.LocalDateTime rotatedAt;
    private java.time.LocalDateTime gracePeriodExpiresAt;


}
