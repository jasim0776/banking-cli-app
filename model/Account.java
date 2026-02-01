package model;

public class Account {

    private String accountHolderName;
    private double balance;

    // Constructor to create a new account
    public Account(String accountHolderName) {
        this.accountHolderName = accountHolderName;
        this.balance = 0.0;
    }

    // Returns the account holder name
    public String getAccountHolderName() {
        return accountHolderName;
    }

    // Returns the current balance
    public double getBalance() {
        return balance;
    }

    // Adds money to the balance
    public void deposit(double amount) {
        balance = balance + amount;
    }

    // Removes money from the balance
    public void withdraw(double amount) {
        balance = balance - amount;
    }
}
