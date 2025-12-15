// Main application entry point for the Banking Service
package main.java;

import main.java.service.Account;
import main.java.service.AccountService;

// Entry point for running simple account operations and printing statement
public class Main {
	// Executes sample deposit/withdraw operations and prints account statement
	public static void main(String[] args) {
		
		System.out.println("Welcome to the Banking Service!");
		AccountService account = new Account(); // Account service used to perform transactions

		account.deposit(-1000, "10-01-2012");
		account.deposit(2000, "13-01-2012");
		account.withdraw(500, "14-01-2012");

		account.printStatement();
	}
}