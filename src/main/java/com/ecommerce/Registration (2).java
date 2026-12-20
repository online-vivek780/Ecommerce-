package com.ecommerce;

import java.util.HashMap;

public class Registration {

    // stores username -> Customer object of all registered users
    public static HashMap<String, Customer> users = new HashMap<>();

    public String register(String username, String email, String password) {
        if (username == null || username.isEmpty() ||
            email == null || email.isEmpty() ||
            password == null || password.isEmpty()) {
            return "All fields are required";
        }
        if (!email.contains("@") || !email.contains(".")) {
            return "Invalid email";
        }
        if (password.length() < 6) {
            return "Password must be at least 6 characters";
        }
        if (users.containsKey(username)) {
            return "Username already exists";
        }
        Customer customer = new Customer(username, email, password);
        users.put(username, customer);
        return "Registration successful";
    }
}
