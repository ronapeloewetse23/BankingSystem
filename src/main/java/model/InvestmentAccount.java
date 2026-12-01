package model;

public class InvestmentAccount extends Account {
    private final double interestRate = 0.05; // 5% monthly

    public InvestmentAccount(String accountNumber, double balance, String branch) {
        super(accountNumber, balance, branch);
        if (balance < 500.00) {
            System.out.println("Warning: Investment account opened below BWP 500.00 threshold.");
        }
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && getBalance() >= amount) {
            setBalance(getBalance() - amount);
            return true;
        }
        return false;
    }

    @Override
    public double calculateInterest() {
        return getBalance() * interestRate;
    }
}