package com.re.SS16.controller;

import com.re.SS16.entity.TransactionHistory;
import com.re.SS16.entity.Wallet;
import com.re.SS16.repository.TransactionHistoryRepository;
import com.re.SS16.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionHistoryRepository transactionHistoryRepository;

    @GetMapping("/")
    public String home(Model model) {

        // Lấy dữ liệu wallet
        List<Wallet> wallets = walletRepository.findAll();

        // Lấy dữ liệu transaction
        List<TransactionHistory> transactions =
                transactionHistoryRepository.findAll();

        // gửi sang HTML
        model.addAttribute("wallets", wallets);
        model.addAttribute("transactions", transactions);

        return "index";
    }
}
