package com.digibank.config;

import com.digibank.entity.BankAccount;
import com.digibank.repository.BankAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initBankDatabase(BankAccountRepository repository) {
        return args -> {
            String targetCc = "1234123412341234";

            // Veritabanında bu kartın olup olmadığını kontrol ediyoruz
            if (repository.findByCcNumber(targetCc).isEmpty()) {
                BankAccount testAccount = new BankAccount();
                
                testAccount.setUserId("cansuaman@gmail.com");
                testAccount.setCcNumber(targetCc);
                testAccount.setCcLimit(new BigDecimal("1000.00"));
                testAccount.setCcBalance(BigDecimal.ZERO);
                testAccount.setCryptoAddress("0xABC123456789");
                testAccount.setCryptoBalanceUsdt(BigDecimal.ZERO);

                repository.save(testAccount);
                System.out.println(">>> DigiBank: Varsayılan test hesabı başarıyla oluşturuldu.");
            } else {
                System.out.println(">>> DigiBank: Test hesabı zaten veritabanında mevcut.");
            }
        };
    }
}