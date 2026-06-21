package com.nihkilpaay.razorpay.vault.entity;

import com.nihkilpaay.razorpay.common.entity.BaseEntity;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "vault_card")
public class VaultCard extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false,length = 4)
    private String lastFour;
    @Column(nullable = false,length = 6)
    private String bin;
    @Column(nullable = false)
    private byte[] encryptedPan;
    @Column(nullable = false)
    private byte[] encryptedDek;
    @Column(nullable = false)
    private String brand;
    @Column(nullable = false)
    private String expiryYear;
    @Column(nullable = false)
    private String cardHolderName;

    private LocalDate deletedAT;

}
