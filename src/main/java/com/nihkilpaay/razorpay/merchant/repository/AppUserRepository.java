package com.nihkilpaay.razorpay.merchant.repository;

import com.nihkilpaay.razorpay.merchant.entity.AppUser;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser,String> {
}
