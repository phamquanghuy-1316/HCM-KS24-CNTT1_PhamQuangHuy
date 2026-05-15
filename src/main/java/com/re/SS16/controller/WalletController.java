package com.re.SS16.controller;

import com.re.SS16.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Controller
public class WalletController {

    @Autowired
    private WalletService walletService;

    @PostMapping("/wallet/transfer")
    public String transfer(

            @RequestParam Long fromWalletId,
            @RequestParam Long toWalletId,
            @RequestParam BigDecimal amount

    ) {

        try {

            walletService.transferMoney(
                    fromWalletId,
                    toWalletId,
                    amount
            );

        } catch (Exception e) {

            walletService.saveSystemLog(
                    "Transfer Failed: " + e.getMessage()
            );
        }

        return "redirect:/";
    }
}
