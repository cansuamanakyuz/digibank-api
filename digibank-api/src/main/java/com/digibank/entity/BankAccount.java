package com.digibank.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity 
@Table(name = "bank_accounts") 
@Data 
public class BankAccount {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String userId;
    private String ccNumber;
    private BigDecimal ccLimit;
    private BigDecimal ccBalance = BigDecimal.ZERO;
    private String cryptoAddress;
    private BigDecimal cryptoBalanceUsdt;

    // --- MANUEL SETTER METODLARI (Hatanın kesin çözümü) ---

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setCcNumber(String ccNumber) {
        this.ccNumber = ccNumber;
    }

    public void setCcLimit(BigDecimal ccLimit) {
        this.ccLimit = ccLimit;
    }

    public void setCryptoAddress(String cryptoAddress) {
        this.cryptoAddress = cryptoAddress;
    }

    public void setCryptoBalanceUsdt(BigDecimal cryptoBalanceUsdt) {
        this.cryptoBalanceUsdt = cryptoBalanceUsdt;
    }

    // --- MEVCUT MANUEL METODLARIN ---

    public BigDecimal getCcLimit() {
        return ccLimit;
    }

    public BigDecimal getCcBalance() {
        return ccBalance;
    }

    public void setCcBalance(BigDecimal ccBalance) {
        this.ccBalance = ccBalance;
    }

    public String getCcNumber() {
        return ccNumber;
    }
}