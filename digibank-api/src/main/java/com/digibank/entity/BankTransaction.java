package com.digibank.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bank_transactions")
public class BankTransaction {
    @Id
    private String id;
    private String bankReferenceId;
    private int amount; 
    private String status;
    private String mfaCode;
    private String paymentType;
    private String callbackUrl;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getBankReferenceId() { return bankReferenceId; }
    public void setBankReferenceId(String bankReferenceId) { this.bankReferenceId = bankReferenceId; }
    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getMfaCode() { return mfaCode; }
    public void setMfaCode(String mfaCode) { this.mfaCode = mfaCode; }
    public String getPaymentType() { return paymentType; }
    public void setPaymentType(String paymentType) { this.paymentType = paymentType; }
    public String getCallbackUrl() { return callbackUrl; }
    public void setCallbackUrl(String callbackUrl) { this.callbackUrl = callbackUrl; }
}