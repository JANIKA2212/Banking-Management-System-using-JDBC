package com.bank;

import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.service.BankingService;
import com.bank.util.DBConnection;
import com.bank.util.InputValidator;

import java.util.List;
import java.util.Scanner;

public class BankingApp {
    private static final BankingService bankingService = new BankingService();
    private static final Scanner scanner = new Scanner(System.in);
    private static Account currentUser = null;

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   WELCOME TO ANTIGRAVITY BANK SYSTEM    ");
        System.out.println("==========================================");

        // Initialize connection and tables
        DBConnection.getConnection();

        boolean running = true;
        while (running) {
            if (currentUser == null) {
                showMainMenu();
            } else {
                showUserMenu();
            }
        }
        DBConnection.closeConnection();
        System.out.println("Thank you for using Antigravity Bank. Goodbye!");
    }

    private static void showMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Create Account");
        System.out.println("2. Login");
        System.out.println("3. Admin Login");
        System.out.println("4. Exit");
        System.out.print("Select an option: ");

        int choice = getIntInput();
        switch (choice) {
            case 1:
                createAccount();
                break;
            case 2:
                login();
                break;
            case 3:
                adminMenu();
                break;
            case 4:
                System.exit(0);
            default:
                System.out.println("Invalid choice. Try again.");
        }
    }

    private static void showUserMenu() {
        System.out.println("\n--- Welcome, " + currentUser.getName() + " ---");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Transfer Money");
        System.out.println("4. Check Balance");
        System.out.println("5. Transaction History");
        System.out.println("6. Mini Statement");
        System.out.println("7. Logout");
        System.out.print("Select an option: ");

        int choice = getIntInput();
        switch (choice) {
            case 1:
                deposit();
                break;
            case 2:
                withdraw();
                break;
            case 3:
                transfer();
                break;
            case 4:
                checkBalance();
                break;
            case 5:
                showHistory();
                break;
            case 6:
                showMiniStatement();
                break;
            case 7:
                currentUser = null;
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void login() {
        System.out.print("Enter Account Number: ");
        int accNo = getIntInput();
        System.out.print("Enter PIN: ");
        String pin = scanner.next();

        currentUser = bankingService.login(accNo, pin);
        if (currentUser != null) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Invalid Account Number or PIN.");
        }
    }

    private static void createAccount() {
        System.out.println("\n--- Create New Account ---");

        System.out.print("Enter Name: ");
        scanner.nextLine(); // consume newline
        String name = scanner.nextLine();
        if (!InputValidator.isValidName(name)) {
            System.out.println("Invalid Name.");
            return;
        }

        System.out.print("Enter Age: ");
        int age = getIntInput();
        if (!InputValidator.isValidAge(age)) {
            System.out.println("You must be 18+ to open an account.");
            return;
        }

        System.out.print("Enter Phone (10 digits): ");
        String phone = scanner.next();
        if (!InputValidator.isValidPhone(phone)) {
            System.out.println("Invalid Phone Number.");
            return;
        }

        System.out.print("Enter Address: ");
        scanner.nextLine();
        String address = scanner.nextLine();

        System.out.print("Set 4-digit PIN: ");
        String pin = scanner.next();

        if (bankingService.createAccount(name, age, phone, address, pin)) {
            System.out.println("Account created successfully!");
        } else {
            System.out.println("Account creation failed.");
        }
    }

    private static void deposit() {
        System.out.print("Enter Amount to Deposit: ");
        double amount = getDoubleInput();
        if (bankingService.deposit(currentUser.getAccountNo(), amount)) {
            System.out.println("Successfully deposited " + amount);
        } else {
            System.out.println("Deposit failed.");
        }
    }

    private static void withdraw() {
        System.out.print("Enter Amount to Withdraw: ");
        double amount = getDoubleInput();
        if (bankingService.withdraw(currentUser.getAccountNo(), amount)) {
            System.out.println("Successfully withdrawn " + amount);
        } else {
            System.out.println("Withdrawal failed or insufficient balance.");
        }
    }

    private static void transfer() {
        System.out.print("Enter Target Account Number: ");
        int toAcc = getIntInput();
        System.out.print("Enter Amount to Transfer: ");
        double amount = getDoubleInput();

        if (bankingService.transfer(currentUser.getAccountNo(), toAcc, amount)) {
            System.out.println("Transfer Successful!");
        } else {
            System.out.println("Transfer Failed.");
        }
    }

    private static void checkBalance() {
        double bal = bankingService.getBalance(currentUser.getAccountNo());
        System.out.printf("Current Balance: %.2f\n", bal);
    }

    private static void showHistory() {
        List<Transaction> history = bankingService.getHistory(currentUser.getAccountNo());
        System.out.println("\n--- Transaction History ---");
        System.out.println("ID | Type       | Amount     | Timestamp");
        for (Transaction t : history) {
            System.out.println(t);
        }
    }

    private static void showMiniStatement() {
        List<Transaction> mini = bankingService.getMiniStatement(currentUser.getAccountNo());
        System.out.println("\n--- Mini Statement (Last 5) ---");
        for (Transaction t : mini) {
            System.out.println(t);
        }
    }

    private static void adminMenu() {
        System.out.print("Enter Admin Password (default: admin123): ");
        String pass = scanner.next();
        if (!pass.equals("admin123")) {
            System.out.println("Unauthorized access!");
            return;
        }

        boolean adminRunning = true;
        while (adminRunning) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. View All Accounts");
            System.out.println("2. Delete Account");
            System.out.println("3. Apply Interest (All)");
            System.out.println("4. Back to Main Menu");
            System.out.print("Select option: ");
            int subChoice = getIntInput();

            switch (subChoice) {
                case 1:
                    List<Account> accounts = bankingService.getAllAccounts();
                    for (Account acc : accounts)
                        System.out.println(acc);
                    break;
                case 2:
                    System.out.print("Enter Account No to Delete: ");
                    int delAcc = getIntInput();
                    if (bankingService.deleteAccount(delAcc))
                        System.out.println("Deleted.");
                    else
                        System.out.println("Failed.");
                    break;
                case 3:
                    System.out.print("Enter Interest Rate (%): ");
                    double rate = getDoubleInput();
                    for (Account acc : bankingService.getAllAccounts()) {
                        bankingService.applyInterest(acc.getAccountNo(), rate);
                    }
                    System.out.println("Interest applied.");
                    break;
                case 4:
                    adminRunning = false;
                    break;
            }
        }
    }

    // Helper methods for robust input
    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static double getDoubleInput() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid amount: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}
