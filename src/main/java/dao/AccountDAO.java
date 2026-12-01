package dao;

import model.Account;
import model.SavingsAccount;
import model.InvestmentAccount;

import java.sql.*;

public class AccountDAO {

    // Create / Insert operation
    public void saveAccount(Account account, String customerId, String accountType) {
        String sql = "INSERT INTO accounts (account_number, balance, branch, account_type, customer_id) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, account.getAccountNumber());
            pstmt.setDouble(2, account.getBalance());
            pstmt.setString(3, account.getBranch());
            pstmt.setString(4, accountType);
            pstmt.setString(5, customerId);
            
            pstmt.executeUpdate();
            System.out.println("Account " + account.getAccountNumber() + " saved to database.");
            
        } catch (SQLException e) {
            System.err.println("Error saving account: " + e.getMessage());
        }
    }

    // Update operation (e.g., updating balance after deposit/withdrawal)
    public void updateBalance(String accountNumber, double newBalance) {
        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, newBalance);
            pstmt.setString(2, accountNumber);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            System.err.println("Error updating balance: " + e.getMessage());
        }
    }
}