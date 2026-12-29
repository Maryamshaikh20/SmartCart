
package com.smartcart;

public class LoginValidator {

    // Validate username
    public boolean isValidUsername(String username) {

        if (username == null || username.isBlank()) {
            return false;
        }

        String cleanedUsername = username.trim();

        return cleanedUsername.matches(
                "^[A-Za-z0-9_]{3,20}$"
        );
    }

    // Validate password
    public boolean isValidPassword(String password) {

        if (password == null) {
            return false;
        }

        return password.length() >= 6
                && password.length() <= 50;
    }

    // Validate login form
    public boolean validateLogin(
            String username,
            String password) {

        return isValidUsername(username)
                && isValidPassword(password);
    }

    // Validate registration form
    public boolean validateRegistration(
            String username,
            String password,
            String confirmPassword) {

        if (!isValidUsername(username)) {
            return false;
        }

        if (!isValidPassword(password)) {
            return false;
        }

        if (confirmPassword == null) {
            return false;
        }

        return password.equals(confirmPassword);
    }

    // Get login validation message
    public String getLoginMessage(
            String username,
            String password) {

        if (username == null || username.isBlank()) {
            return "Please enter your username.";
        }

        if (!isValidUsername(username)) {
            return "Username must be 3-20 characters (letters, numbers or underscore).";
        }

        if (password == null || password.isBlank()) {
            return "Please enter your password.";
        }

        if (!isValidPassword(password)) {
            return "Password must contain at least 6 characters.";
        }

        return "Login information is valid.";
    }

    // Get registration validation message
    public String getRegistrationMessage(
            String username,
            String password,
            String confirmPassword) {

        if (!isValidUsername(username)) {
            return "Enter a valid username (3-20 characters).";
        }

        if (!isValidPassword(password)) {
            return "Password must contain at least 6 characters.";
        }

        if (confirmPassword == null
                || !password.equals(confirmPassword)) {
            return "Passwords do not match.";
        }

        return "Registration information is valid.";
    }
}
