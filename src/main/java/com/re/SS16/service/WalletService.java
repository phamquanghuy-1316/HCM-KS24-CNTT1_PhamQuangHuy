package com.re.SS16.service;

import com.re.SS16.entity.TransactionHistory;
import com.re.SS16.entity.Wallet;
import com.re.SS16.repository.TransactionHistoryRepository;
import com.re.SS16.repository.WalletRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionHistoryRepository transactionHistoryRepository;

    @Transactional
    public void transferMoney(Long fromWalletId,
                              Long toWalletId,
                              BigDecimal amount) {

        Wallet walletA = walletRepository
                .findById(fromWalletId)
                .orElseThrow();

        Wallet walletB = walletRepository
                .findById(toWalletId)
                .orElseThrow();

        // Kiểm tra số dư
        if(walletA.getBalance().compareTo(amount) < 0){
            throw new RuntimeException("Không đủ tiền");
        }

        // Trừ tiền ví A
        walletA.setBalance(
                walletA.getBalance().subtract(amount)
        );

        // Cộng tiền ví B
        walletB.setBalance(
                walletB.getBalance().add(amount)
        );

        // Lưu wallet
        walletRepository.save(walletA);
        walletRepository.save(walletB);


        TransactionHistory history =
                new TransactionHistory();

        history.setAmount(amount);

        // gắn transaction cho ví gửi
        history.setWallet(walletA);

        transactionHistoryRepository.save(history);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {

        System.out.println("SAVE LOG: " + message);
    }
}
