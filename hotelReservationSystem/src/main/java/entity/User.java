package main.java.entity;

public class User {
    private final int userId;
    private int balance;

    public User(int userId, int balance) {
        this.userId = userId;
        this.balance = balance;
    }

    public User(User other) {
        this.userId = other.userId;
        this.balance = other.balance;
    }

    public int getUserId() { return userId; }
    public int getBalance() { return balance; }

    public void setBalance(int balance) { this.balance = balance; }

    @Override
    public String toString() {
        return "User{" +
               "id=" + userId +
               ", balance=" + balance +
               '}';
    }
}