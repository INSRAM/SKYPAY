package main.java.service;

// Service interface for account operations
public interface AccountService {
    
    void deposit(int amount, String date);
    void withdraw(int amount, String date);
    void printStatement();
}
