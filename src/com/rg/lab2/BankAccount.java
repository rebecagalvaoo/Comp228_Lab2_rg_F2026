
package com.rg.lab2;

public class BankAccount {

    // Account information
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolderName,
                       double balance) {

        if (accountNumber == null || !accountNumber.matches("\\d{9}")) {
            throw new IllegalArgumentException(
                    "Account number must contain exactly 9 digits.");
        }

        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Account holder name cannot be blank.");
        }

        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException(
                    "Initial balance cannot be negative or invalid.");
        }

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = Math.round(balance * 100.0) / 100.0;
    }

    // Deposit method
    public void deposit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be greater than zero.");
        }

        balance = Math.round((balance + amount) * 100.0) / 100.0;

        System.out.printf("Deposit successful! New balance: $%.2f%n",
                balance);
    }

    // Withdraw method
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient funds! Available balance: $" +
                            String.format("%.2f", balance));
        }

        balance = Math.round((balance - amount) * 100.0) / 100.0;

        System.out.printf("Withdrawal successful! New balance: $%.2f%n",
                balance);
    }

    // Display account information
    public void displayAccountInfo() {

        System.out.println("\n----- Account Information -----");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.printf("Balance: $%.2f%n", balance);
    }
}
