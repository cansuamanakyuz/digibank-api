package com.digibank.controller;

import com.digibank.dto.*;
import com.digibank.service.BankService;
import org.springframework.beans.factory.annotation.Value; // Eksik olan buydu
import org.springframework.http.HttpStatus;             // Eksik olan buydu
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController 
@RequestMapping("/api/bank")
public class BankController {

    private final BankService bankService;

    @Value("${digibank.api.key}")
    private String validApiKey;

    // Lombok yerine manuel constructor (Hata riskini sıfırlar)
    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    @PostMapping("/process-payment")
    public ResponseEntity<BankProcessRes> process(
            @RequestHeader(value = "X-API-KEY", required = false) String apiKey, 
            @RequestBody BankProcessReq req) {
        
        if (validApiKey == null || !validApiKey.equals(apiKey)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(bankService.initPayment(req));
    }

    @PostMapping("/verify-mfa")
    public ResponseEntity<?> verify(@RequestBody BankVerifyReq req) {
        String result = bankService.verifyMfa(req.paymentId(), req.mfaCode());
        
        if ("SUCCESS".equals(result)) {
            return ResponseEntity.ok(java.util.Map.of("status", "SUCCESS"));
        } else {
            // Hatalı kod durumunda 400 dönerse RestTemplate Catch bloğuna düşer
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                 .body(java.util.Map.of("status", "FAILED", "message", result));
        }
    }
}