package main.java.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import main.java.exception.BankingServiceException;
import main.java.model.Transaction;

public class Account implements AccountService {

    // Stores all account transactions in memory
    private final List<Transaction> transactions = new ArrayList<>();

    // Holds the current account balance
    private int balance = 0;

    // Formatter for parsing input dates (dd-MM-yyyy)
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Formatter for displaying dates in statements (dd/MM/yyyy)
    private static final DateTimeFormatter OUTPUT_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public void deposit(int amount, String date) {
        try {
            validateAmount(amount);          // Validate deposit amount
            LocalDate txDate = parseDate(date); // Parse and validate input date

            balance += amount;               // Update balance
            transactions.add(new Transaction(txDate, amount, balance)); // Save transaction snapshot

            System.out.println("Deposited " + amount + " on "
                    + txDate.format(OUTPUT_FORMATTER)
                    + ". New Balance: " + balance);
        } catch (BankingServiceException e) {
            // Handles business validation errors (amount/date)
            System.err.println("Deposit Failed: " + e.getMessage());
        } catch (Exception e) {
            // Safety net for any unexpected runtime errors
            System.err.println("An unexpected error occurred during deposit: " + e.getMessage());
        }
    }

    @Override
    public void withdraw(int amount, String date) {
        try {
            validateAmount(amount);          // Validate withdrawal amount

            // Ensure sufficient balance before withdrawing
            if (amount > balance) {
                throw new BankingServiceException("Insufficient balance.");
            }

            LocalDate txDate = parseDate(date); // Parse and validate input date
            balance -= amount;               // Update balance
            transactions.add(new Transaction(txDate, -amount, balance)); // Save transaction snapshot

            System.out.println("Withdrew " + amount + " on "
                    + txDate.format(OUTPUT_FORMATTER)
                    + ". New Balance: " + balance);
        } catch (BankingServiceException e) {
            // Handles business validation errors (amount/date/balance)
            System.err.println("Withdrawal Failed: " + e.getMessage());
        } catch (Exception e) {
            // Safety net for any unexpected runtime errors
            System.err.println("An unexpected error occurred during withdrawal: " + e.getMessage());
        }
    }

    @Override
    public void printStatement() {
        System.out.println("\nDATE | AMOUNT | BALANCE");

        // Print transactions sorted by date (latest first)
        transactions.stream()
                .sorted((t1, t2) -> t2.getDate().compareTo(t1.getDate()))
                .forEach(tx -> System.out.printf(
                        "%s | %d | %d%n",
                        tx.getDate().format(OUTPUT_FORMATTER),
                        tx.getAmount(),
                        tx.getBalance()));
    }

    private void validateAmount(int amount) {
        // Business rule: amount must be greater than zero
        if (amount <= 0) {
            throw new BankingServiceException("Amount must be positive.");
        }
    }

    private LocalDate parseDate(String date) {
        try {
            // Parse date using strict expected format
            return LocalDate.parse(date, FORMATTER);
        } catch (Exception e) {
            // Convert parsing error into domain-specific exception
            throw new BankingServiceException(
                    "Invalid date format. Expected dd-MM-yyyy. Received: " + date);
        }
    }
}
