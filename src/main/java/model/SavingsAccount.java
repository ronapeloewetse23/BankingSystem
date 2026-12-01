package model;

public class SavingsAccount extends Account {
    private final double interestRate = 0.0005; // 0.05% monthly

    public SavingsAccount(String accountNumber, double balance, String branch) {
        super(accountNumber, balance, branch);
    }

    @Override
    public boolean withdraw(double amount) {
        // Savings account does not allow any withdrawals
        System.out.println("Withdrawal denied: Savings accounts do not permit withdrawals.");
        return false;
    }

    @Override
    public double calculateInterest() {
        return getBalance() * interestRate;
    }
}