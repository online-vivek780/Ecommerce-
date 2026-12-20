package com.ecommerce;

public class Login {

    // true when a user is logged in
    public static boolean loggedIn = false;

    public String login(String username, String password) {
        if (username == null || username.isEmpty() ||
            password == null || password.isEmpty()) {
            return "Username and password required";
        }
        Customer customer = Registration.users.get(username);
        if (customer != null && customer.getPassword().equals(password)) {
            loggedIn = true;
            return "Login successful";
        }
        return "Invalid username or password";
    }
}
