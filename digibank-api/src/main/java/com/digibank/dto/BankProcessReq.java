package com.digibank.dto;

/**
 * SmartParking (Client) tarafındaki veri sırasına göre uyumlandırılmış Record.
 * Java Record'larda constructor parametre sırası çok kritiktir.
 */
public record BankProcessReq(
    String cardNumber,    // 1. sırada kart numarası bekliyoruz
    int amount,           // 2. sırada tutar (birim tutar: 500, 5000 vb.)
    String paymentId,     // 3. sırada işlem ID'si
    String paymentType,   // 4. sırada ödeme tipi (PACKAGE_PURCHASE vb.)
    String callbackUrl,   // 5. sırada geri dönüş URL'si
    String expiryDate,    // Opsiyonel alanlar sona
    String cryptoAddress
) {}