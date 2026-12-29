
package com.smartcart;

public class UserAccount {

    private String username;
    private String password;
    private String role;
    private Customer customer;

    // Constructor
    public UserAccount(
            String username,
            String password,
            String role,
            Customer customer) {

        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException(
                    "Username cannot be empty."
            );
        }

        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException(
                    "Password cannot be empty."
            );
        }

        if (role == null ||
                (!role.equalsIgnoreCase("ADMIN")
                && !role.equalsIgnoreCase("USER"))) {

            throw new IllegalArgumentException(
                    "Role must be ADMIN or USER."
            );
        }

        this.username = username.trim();
        this.password = password;
        this.role = role.toUpperCase();
        this.customer = customer;
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public Customer getCustomer() {
        return customer;
    }

    // Check password
    public boolean checkPassword(String enteredPassword) {

        return enteredPassword != null
                && password.equals(enteredPassword);
    }

    // Update password
    public boolean changePassword(
            String oldPassword,
            String newPassword) {

        if (!checkPassword(oldPassword)) {
            return false;
        }

        if (newPassword == null ||
                newPassword.trim().length() < 6) {
            return false;
        }

        password = newPassword;

        return true;
    }

    // Check account role
    public boolean isAdmin() {
        return role.equals("ADMIN");
    }

    public boolean isUser() {
        return role.equals("USER");
    }
}
