# Banking Management System

A Java Console Application developed using JDBC and SQLite.

## Features
- **User Management**: Create account, Login with PIN.
- **Account Operations**: Deposit, Withdraw, Transfer, Check Balance.
- **Transaction History**: View all logs or mini statement.
- **Security**: PIN hashing using SHA-256.
- **Admin Panel**: View all accounts, Delete account, Apply Interest.

## Project Structure
- `com.bank`: Contains the main entry point.
- `com.bank.model`: Data models (Account, Transaction).
- `com.bank.dao`: Data Access Objects for DB interaction.
- `com.bank.service`: Business logic layer.
- `com.bank.util`: Utility classes (DB connection, Security, Validation).

## How to Run
1. **Download SQLite JDBC Driver**: You need the `sqlite-jdbc-x.x.x.jar` (e.g., version 3.45.1.0).
2. **Compile**:
   ```bash
   javac -d bin -cp "lib/sqlite-jdbc.jar" src/com/bank/**/*.java
   ```
3. **Run**:
   ```bash
   java -cp "bin;lib/sqlite-jdbc.jar" com.bank.BankingApp
   ```
   *(On Linux/Mac use `:` instead of `;` in classpath)*

## Admin Credentials
- **Password**: `admin123`
