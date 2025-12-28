package com.digibank.service;

import com.digibank.entity.BankAccount;
import com.digibank.entity.BankTransaction;
import com.digibank.repository.BankAccountRepository;
import com.digibank.repository.BankTransactionRepository;
import com.digibank.dto.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.UUID;
import java.util.Optional;

@Service
public class BankService {

    private final BankTransactionRepository transactionRepo;
    private final BankAccountRepository accountRepo;

    public BankService(BankTransactionRepository transactionRepo, BankAccountRepository accountRepo) {
        this.transactionRepo = transactionRepo;
        this.accountRepo = accountRepo;
    }

    public BankProcessRes initPayment(BankProcessReq req) {
        // Kart kontrolü
        Optional<BankAccount> accOpt = accountRepo.findByCcNumber(req.cardNumber());
        
        if (accOpt.isEmpty()) {
            return new BankProcessRes("FAILED", null, null, "Hata: Kart kaydı bulunamadı!");
        }

        BankAccount acc = accOpt.get();
        BigDecimal paymentAmount = new BigDecimal(req.amount());

        // Limit kontrolü
        BigDecimal availableLimit = acc.getCcLimit().subtract(acc.getCcBalance());
        if (availableLimit.compareTo(paymentAmount) < 0) {
            return new BankProcessRes("FAILED", null, null, "Hata: Yetersiz Limit!");
        }

        BankTransaction txn = new BankTransaction();
        txn.setId(req.paymentId());
        txn.setAmount(req.amount());
        txn.setBankReferenceId(UUID.randomUUID().toString());
        txn.setMfaCode("123456"); 
        txn.setStatus("MFA_REQUIRED");
        txn.setPaymentType(req.paymentType()); 
        txn.setCallbackUrl(req.callbackUrl()); 

        transactionRepo.save(txn);

        return new BankProcessRes(
            "MFA_REQUIRED",
            txn.getBankReferenceId(),
            txn.getMfaCode(),
            "Lütfen 123456 kodunu kullanın."
        );
    }

    public String verifyMfa(String paymentId, String code) {
        Optional<BankTransaction> txnOpt = transactionRepo.findById(paymentId);
        if (txnOpt.isPresent()) {
            BankTransaction txn = txnOpt.get();
            if (txn.getMfaCode().equals(code)) {
                txn.setStatus("SUCCESS");
                transactionRepo.save(txn);
                return "SUCCESS";
            }
            return "INVALID_CODE";
        }
        return "TRANSACTION_NOT_FOUND";
    }
}