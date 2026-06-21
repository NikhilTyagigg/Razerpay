package com.nihkilpaay.razorpay.merchant.controller;

import com.nihkilpaay.razorpay.merchant.dto.request.CreateApiKeyRequest;
import com.nihkilpaay.razorpay.merchant.dto.response.ApiKeyCreateResponse;
import com.nihkilpaay.razorpay.merchant.dto.response.ApiKeyResponse;
import com.nihkilpaay.razorpay.merchant.services.ApiKeyService;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/merchant/{merchantId}/api-keys")
@RequiredArgsConstructor
public class ApiKeyController {
private final ApiKeyService apiKeyService;

@PostMapping
    public ResponseEntity<ApiKeyCreateResponse>create(@PathVariable UUID merchantId,
                                                      @Valid @RequestBody CreateApiKeyRequest request)
{
    return ResponseEntity.status(HttpStatus.CREATED).body(apiKeyService.create(merchantId,request));
}
@GetMapping
    public ResponseEntity<List<ApiKeyResponse>>listByMerchant(@PathVariable UUID merchantId)
{
    return ResponseEntity.ok(apiKeyService.listBYMerchant(merchantId));
}
@DeleteMapping("/keyId")
    public ResponseEntity<Void> revoke(@PathVariable UUID merchantId,@RequestBody UUID keyId)
{
    apiKeyService.revoke(merchantId,keyId);
    return ResponseEntity.noContent().build();
}
@PostMapping("/{keyId}/rotate")
    public ResponseEntity<ApiKeyCreateResponse> rotateKey(@PathVariable UUID merchantId,@PathVariable UUID keyId)
{
    System.out.println("vvv");
    return ResponseEntity.ok(apiKeyService.rotate(merchantId,keyId));
}
}
