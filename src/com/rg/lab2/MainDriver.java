
package com.rg.lab2;

import java.util.Scanner;

public class MainDriver {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount[] accounts = new BankAccount[3];

        System.out.println("================================");
        System.out.println("       BANKING SYSTEM");
        System.out.println("================================");

        // Create three bank accounts
        for (int i = 0; i < accounts.length; i++) {

            System.out.println("\nCreate Account " + (i + 1));

            boolean validAccount = false;

            while (!validAccount) {

                try {
                    System.out.print("Enter account number (9 digits): ");
                    String accountNumber = sc.nextLine();

                    System.out.print("Enter account holder name: ");
                    String name = sc.nextLine();

                    double balance = readDouble(sc,
                            "Enter initial balance: $");

                    accounts[i] = new BankAccount(
                            accountNumber, name, balance);

                    System.out.println("Account created successfully!");

                    validAccount = true;

                } catch (IllegalArgumentException e) {

                    System.out.println("Error: " + e.getMessage());
                    System.out.println("Please try again.\n");
                }
            }
        }

        // Perform transactions for each account
        for (int i = 0; i < accounts.length; i++) {

            System.out.println("\n================================");
            System.out.println("Transactions for Account " + (i + 1));
            System.out.println("================================");

            accounts[i].displayAccountInfo();

            // Deposit transaction
            try {

                double depositAmount = readDouble(sc,
                        "\nEnter deposit amount: $");

                accounts[i].deposit(depositAmount);

            } catch (IllegalArgumentException e) {

                System.out.println("Deposit Error: " + e.getMessage());

            } finally {

                System.out.println("Deposit transaction processed.");
            }

            // Withdrawal transaction
            try {

                double withdrawAmount = readDouble(sc,
                        "\nEnter withdrawal amount: $");

                accounts[i].withdraw(withdrawAmount);

            } catch (InsufficientFundsException e) {

                System.out.println("Withdrawal Error: " + e.getMessage());

            } catch (IllegalArgumentException e) {

                System.out.println("Withdrawal Error: " + e.getMessage());

            } finally {

                System.out.println("Withdrawal transaction processed.");
            }

            accounts[i].displayAccountInfo();
        }

        System.out.println("\n================================");
        System.out.println("All transactions completed!");
        System.out.println("Thank you for using our Banking System.");
        System.out.println("================================");

        sc.close();
    }

    // Read valid numeric input
    public static double readDouble(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            try {

                double value = Double.parseDouble(sc.nextLine());

                if (!Double.isFinite(value)) {
                    System.out.println("Please enter a valid number.");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }
}
