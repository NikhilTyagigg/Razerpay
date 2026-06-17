package com.nihkilpaay.razorpay.merchant.controller;

import com.nihkilpaay.razorpay.common.exception.ErrorResponse;
import com.nihkilpaay.razorpay.common.exception.ResourceNotFoundException;
import com.nihkilpaay.razorpay.merchant.dto.request.MerchantSignupRequest;
import com.nihkilpaay.razorpay.merchant.dto.response.MerchantResponse;
import com.nihkilpaay.razorpay.merchant.entity.Merchant;
import com.nihkilpaay.razorpay.merchant.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
@PostMapping("/signup")
    public ResponseEntity<MerchantResponse> signup(@RequestBody @Valid MerchantSignupRequest request) {
    return  ResponseEntity.status(HttpStatus.CREATED).body(authService.signup(request));
}
@ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handlenotfound(ResourceNotFoundException ex) {
    String errorCode= ex.getResourceName().toUpperCase()+"NOT_FOUND";
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ErrorResponse.of(errorCode,ex.getMessage()));

}
}
