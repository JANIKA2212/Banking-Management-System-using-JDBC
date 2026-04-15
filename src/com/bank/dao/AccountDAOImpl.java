package com.bank.dao;

import com.bank.model.Account;
import com.bank.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAOImpl implements AccountDAO {

    @Override
    public boolean createAccount(Account account) {
        String sql = "INSERT INTO accounts (name, age, phone, address, balance, pin) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, account.getName());
            pstmt.setInt(2, account.getAge());
            pstmt.setString(3, account.getPhone());
            pstmt.setString(4, account.getAddress());
            pstmt.setDouble(5, account.getBalance());
            pstmt.setString(6, account.getPin());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error creating account: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Account getAccount(int accountNo) {
        String sql = "SELECT * FROM accounts WHERE account_no = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, accountNo);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToAccount(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching account: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Account getAccountWithPin(int accountNo, String hashedPin) {
        String sql = "SELECT * FROM accounts WHERE account_no = ? AND pin = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, accountNo);
            pstmt.setString(2, hashedPin);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToAccount(rs);
            }
        } catch (SQLException e) {
            System.err.println("Login error: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean updateBalance(int accountNo, double amount) {
        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_no = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, amount);
            pstmt.setInt(2, accountNo);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating balance: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteAccount(int accountNo) {
        String sql = "DELETE FROM accounts WHERE account_no = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, accountNo);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting account: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateAccount(Account account) {
        String sql = "UPDATE accounts SET name=?, age=?, phone=?, address=? WHERE account_no=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, account.getName());
            pstmt.setInt(2, account.getAge());
            pstmt.setString(3, account.getPhone());
            pstmt.setString(4, account.getAddress());
            pstmt.setInt(5, account.getAccountNo());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating account: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Account> getAllAccounts() {
        List<Account> accounts = new ArrayList<>();
        String sql = "SELECT * FROM accounts";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                accounts.add(mapResultSetToAccount(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error listing accounts: " + e.getMessage());
        }
        return accounts;
    }

    private Account mapResultSetToAccount(ResultSet rs) throws SQLException {
        Account acc = new Account();
        acc.setAccountNo(rs.getInt("account_no"));
        acc.setName(rs.getString("name"));
        acc.setAge(rs.getInt("age"));
        acc.setPhone(rs.getString("phone"));
        acc.setAddress(rs.getString("address"));
        acc.setBalance(rs.getDouble("balance"));
        acc.setPin(rs.getString("pin"));
        return acc;
    }
}
