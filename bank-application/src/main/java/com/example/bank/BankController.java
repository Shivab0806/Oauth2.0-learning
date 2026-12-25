package com.example.bank;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("api/bank/")
public class BankController {

    public record Transaction(Long id, String transaction, LocalDate date) {}

    @GetMapping("balance")
    public String getBalance(){
        return "Your Bank Balance is : "+5000;
    }

    @GetMapping("transaction")
    public List<Transaction> getTransactionHistory(){
        return getTransactions();
    }

    @GetMapping("/admin/reports")
    public String getAdminReports() {
        return "Confidential ADMIN banking reports";
    }

    public static List<Transaction> getTransactions() {
        return List.of(
                new Transaction(1L, "Deposit", LocalDate.of(2026, 1, 5)),
                new Transaction(2L, "Withdrawal", LocalDate.of(2026, 1, 10)),
                new Transaction(3L, "Transfer", LocalDate.of(2026, 2, 15)),
                new Transaction(4L, "Payment", LocalDate.of(2026, 2, 20)),
                new Transaction(5L, "Deposit", LocalDate.of(2026, 3, 8)),
                new Transaction(6L, "Refund", LocalDate.of(2026, 3, 12)),
                new Transaction(7L, "Withdrawal", LocalDate.of(2026, 4, 18)),
                new Transaction(8L, "Transfer", LocalDate.of(2026, 5, 22)),
                new Transaction(9L, "Payment", LocalDate.of(2026, 6, 10)),
                new Transaction(10L, "Deposit", LocalDate.of(2026, 7, 25))
        );
    }
}
