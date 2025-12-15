package main.java.model;

import java.time.LocalDate;

public class Transaction {

    // Date on which the transaction occurred
    private final LocalDate date;

    // Transaction amount (positive for deposit, negative for withdrawal)
    private final int amount;

    // Account balance immediately after this transaction
    private final int balance;

    // Creates an immutable transaction record
    public Transaction(LocalDate date, int amount, int balance) {
        this.date = date;
        this.amount = amount;
        this.balance = balance;
    }

    // Returns the transaction date
    public LocalDate getDate() {
        return date;
    }

    // Returns the transaction amount
    public int getAmount() {
        return amount;
    }

    // Returns the balance after the transaction
    public int getBalance() {
        return balance;
    }
}

