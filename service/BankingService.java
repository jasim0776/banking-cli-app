package service;

import java.util.Scanner;

public class BankingService {

    private Scanner scanner;
    private double balance;

    public BankingService(Scanner scanner) {
        this.scanner = scanner;
        this.balance = 0.0;
    }

    // Starts the banking application
    public void start() {

        boolean isRunning = true;

        while (isRunning) {

            // Show menu options
            System.out.println();
            System.out.println("--- Banking App Menu ---");
            System.out.println("1. Show balance");
            System.out.println("2. Deposit money");
            System.out.println("3. Withdraw money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            // Read user choice as String
            String input = scanner.nextLine();
            int choice;

            // Convert choice to number
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
                continue;
            }

            // Handle user choice
            switch (choice) {

                case 1:
                    showBalance();
                    break;

                case 2:
                    depositMoney();
                    break;

                case 3:
                    withdrawMoney();
                    break;

                case 4:
                    isRunning = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    // Shows the current balance
    private void showBalance() {
        System.out.println("Current balance: $" + balance);
    }

    // Handles depositing money
    private void depositMoney() {

        System.out.print("Enter amount to deposit: ");
        String input = scanner.nextLine();
        double amount;

        // Convert input to number
        try {
            amount = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
            return;
        }

        // Check amount validity
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        balance = balance + amount;
        System.out.println("Deposit successful.");
    }

    // Handles withdrawing money
    private void withdrawMoney() {

        System.out.print("Enter amount to withdraw: ");
        String input = scanner.nextLine();
        double amount;

        // Convert input to number
        try {
            amount = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
            return;
        }

        // Validate withdrawal
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }

        balance = balance - amount;
        System.out.println("Withdrawal successful.");
    }
}
