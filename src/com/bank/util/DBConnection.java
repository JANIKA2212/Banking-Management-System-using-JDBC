package com.bank.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * DBConnection utility class to manage database connectivity using SQLite.
 * It also handles the automatic creation of tables if they don't exist.
 */
public class DBConnection {
    private static final String DB_URL = "jdbc:sqlite:banking.db";
    private static Connection connection = null;

    private DBConnection() {}

    public static Connection getConnection() {
        if (connection == null) {
            try {
                // Initialize SQLite JDBC driver (optional for modern JDBC, but good for clarity)
                Class.forName("org.sqlite.JDBC");
                connection = DriverManager.getConnection(DB_URL);
                System.out.println("Connected to SQLite database: banking.db");
                createTables();
            } catch (ClassNotFoundException | SQLException e) {
                System.err.println("Error connecting to database: " + e.getMessage());
            }
        }
        return connection;
    }

    private static void createTables() {
        String createAccountsTable = "CREATE TABLE IF NOT EXISTS accounts (" +
                "account_no INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "age INTEGER NOT NULL," +
                "phone TEXT NOT NULL," +
                "address TEXT NOT NULL," +
                "balance REAL DEFAULT 0.0," +
                "pin TEXT NOT NULL" +
                ");";

        String createTransactionsTable = "CREATE TABLE IF NOT EXISTS transactions (" +
                "transaction_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "account_no INTEGER," +
                "type TEXT NOT NULL," +
                "amount REAL NOT NULL," +
                "timestamp DATETIME DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY (account_no) REFERENCES accounts(account_no)" +
                ");";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createAccountsTable);
            stmt.execute(createTransactionsTable);
            // System.out.println("Database tables checked/created successfully.");
        } catch (SQLException e) {
            System.err.println("Error creating tables: " + e.getMessage());
        }
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}
