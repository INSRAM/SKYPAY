package main.java.service;

import java.util.ArrayList;
import java.util.List;

import main.java.entity.User;

public class UserService {

    private final List<User> users = new ArrayList<>();

    public User findUserById(int userId) {
        return users.stream()
                .filter(u -> u.getUserId() == userId)
                .findFirst()
                .orElse(null);
    }

    public void setUser(int userId, int balance) {
        User user = findUserById(userId);

        if (user != null) {
            user.setBalance(balance);
            System.out.println("UPDATED User " + userId);
        } else {
            users.add(new User(userId, balance));
            System.out.println("CREATED User " + userId);
        }
    }

    public List<User> getUsers() {
        return users;
    }
}
