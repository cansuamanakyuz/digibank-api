package com.digibank.dto;

public record BankVerifyReq(
    String paymentId, 
    String mfaCode
) {}