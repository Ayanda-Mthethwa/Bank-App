package com.bank;

public class CheckingAccount extends BankAccount {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, String accountHolder, double balance, double overdraftLimit) {
        super(accountNumber, accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) throws Exception {
        if (amount > getBalance() + overdraftLimit) {
            throw new Exception("Overdraft limit exceeded!");
        }
        super.withdraw(amount);
    }
}