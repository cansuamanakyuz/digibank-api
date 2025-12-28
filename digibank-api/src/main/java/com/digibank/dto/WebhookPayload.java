package com.digibank.dto;

public record WebhookPayload(
    String txnId, 
    String finalStatus // SUCCESS veya FAILED
) {}