package com.bank.dao;

import com.bank.model.Transaction;
import com.bank.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAOImpl implements TransactionDAO {

    @Override
    public boolean logTransaction(int accountNo, String type, double amount) {
        String sql = "INSERT INTO transactions (account_no, type, amount) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, accountNo);
            pstmt.setString(2, type);
            pstmt.setDouble(3, amount);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error logging transaction: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Transaction> getHistory(int accountNo) {
        return fetchTransactions("SELECT * FROM transactions WHERE account_no = ? ORDER BY timestamp DESC", accountNo);
    }

    @Override
    public List<Transaction> getMiniStatement(int accountNo, int limit) {
        String sql = "SELECT * FROM transactions WHERE account_no = ? ORDER BY timestamp DESC LIMIT " + limit;
        return fetchTransactions(sql, accountNo);
    }

    private List<Transaction> fetchTransactions(String sql, int accountNo) {
        List<Transaction> history = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, accountNo);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Transaction t = new Transaction();
                t.setTransactionId(rs.getInt("transaction_id"));
                t.setAccountNo(rs.getInt("account_no"));
                t.setType(rs.getString("type"));
                t.setAmount(rs.getDouble("amount"));
                t.setTimestamp(rs.getString("timestamp"));
                history.add(t);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching transactions: " + e.getMessage());
        }
        return history;
    }
}
