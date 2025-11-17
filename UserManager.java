package MyFirstApp;

import java.io.*;
import java.util.*;

public class UserManager {
    private final List<User> users;
    private final String filename = "users.txt";

    public UserManager() {
        users = new ArrayList<>();
        loadUsers();
    }

    public void registerUser(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                System.out.println("Username already exists!");
                return;
            }
        }
        users.add(new User(username, password));
        saveUsers();
        System.out.println("User registered successfully!");
    }

    public User loginUser(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.checkPassword(password)) {
                System.out.println("Login successful!");
                return u;
            }
        }
        System.out.println("Invalid credentials!");
        return null;
    }

    private void loadUsers() {
        users.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                User u = User.fromFileString(line);
                if (u != null) users.add(u);
            }
        } catch (IOException ignored) {}
    }

    private void saveUsers() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (User u : users) {
                writer.write(u.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }
}
