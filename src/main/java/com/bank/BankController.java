package com.bank;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
public class BankController {

    private Map<String, BankAccount> accounts = new HashMap<>();

    public BankController() {
        accounts.put("SA001", new SavingsAccount("SA001", "Alice", 1000, 5));
        accounts.put("CA001", new CheckingAccount("CA001", "Bob", 500, 200));
    }

    @PostMapping("/deposit")
    public Map<String,String> deposit(@RequestBody Map<String,String> data) {
        String accNum = data.get("accountNumber");
        double amount = Double.parseDouble(data.get("amount"));
        BankAccount account = accounts.get(accNum);
        Map<String,String> response = new HashMap<>();
        if(account != null) {
            account.deposit(amount);
            response.put("message", "Deposit successful. New balance: " + account.getBalance());
        } else {
            response.put("message", "Account not found");
        }
        return response;
    }

    @PostMapping("/withdraw")
    public Map<String,String> withdraw(@RequestBody Map<String,String> data) {
        String accNum = data.get("accountNumber");
        double amount = Double.parseDouble(data.get("amount"));
        BankAccount account = accounts.get(accNum);
        Map<String,String> response = new HashMap<>();
        if(account != null) {
            try {
                account.withdraw(amount);
                response.put("message", "Withdraw successful. New balance: " + account.getBalance());
            } catch(Exception e) {
                response.put("message", e.getMessage());
            }
        } else {
            response.put("message", "Account not found");
        }
        return response;
    }

    @PostMapping("/transfer")
    public Map<String,String> transfer(@RequestBody Map<String,String> data) {
        String fromAcc = data.get("fromAccount");
        String toAcc = data.get("toAccount");
        double amount = Double.parseDouble(data.get("amount"));
        BankAccount from = accounts.get(fromAcc);
        BankAccount to = accounts.get(toAcc);
        Map<String,String> response = new HashMap<>();
        if(from != null && to != null) {
            try {
                from.withdraw(amount);
                to.deposit(amount);
                response.put("message", "Transfer successful");
            } catch(Exception e) {
                response.put("message", e.getMessage());
            }
        } else {
            response.put("message", "One or both accounts not found");
        }
        return response;
    }
}