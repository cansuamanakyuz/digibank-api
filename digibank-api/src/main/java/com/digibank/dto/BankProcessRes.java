package com.digibank.dto;

public record BankProcessRes(
    String status,    // MFA_REQUIRED
    String bankTxnId, 
    String mfaCode,   // Üretilen 6 haneli kod
    String message
) {}