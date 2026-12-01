package controller;

import model.Account;

public class AccountController {
    private Account account; // Reference to the core domain model

    public AccountController(Account account) {
        this.account = account;
    }

    // Handles the deposit request from the View
    public String handleDeposit(String amountStr) {
        try {
            double amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                return "Error: Deposit amount must be greater than zero.";
            }
            
            // Orchestrate business logic on the core model
            account.deposit(amount);
            return "Success! New Balance: BWP " + account.getBalance();
            
        } catch (NumberFormatException e) {
            return "Error: Please enter a valid numeric value.";
        }
    }

    // Handles withdrawal request from the View
    public String handleWithdrawal(String amountStr) {
        try {
            double amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                return "Error: Withdrawal amount must be greater than zero.";
            }
            
            // Call model withdrawal method (will enforce account-specific rules)
            boolean success = account.withdraw(amount);
            if (success) {
                return "Success! Withdrawn: BWP " + amount + ". Remaining Balance: BWP " + account.getBalance();
            } else {
                return "Transaction Denied: Withdrawal rules violated for this account type.";
            }
            
        } catch (NumberFormatException e) {
            return "Error: Please enter a valid numeric value.";
        }
    }
}