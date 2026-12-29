
package com.smartcart;

public class UserAccountManager {

    private UserAccount[] accounts;
    private int size;

    private static final int INITIAL_CAPACITY = 10;

    public UserAccountManager() {

        accounts = new UserAccount[INITIAL_CAPACITY];
        size = 0;

        // Default Admin account
        createAccount(
                "admin",
                "Admin@123",
                "ADMIN",
                null
        );
    }

    // Expand account array
    private void expandCapacity() {

        UserAccount[] newAccounts =
                new UserAccount[accounts.length * 2];

        for (int i = 0; i < size; i++) {
            newAccounts[i] = accounts[i];
        }

        accounts = newAccounts;
    }

    // Create new account
    public boolean createAccount(
            String username,
            String password,
            String role,
            Customer customer) {

        if (username == null || username.isBlank()
                || password == null || password.length() < 6
                || role == null) {
            return false;
        }

        if (!role.equalsIgnoreCase("ADMIN")
                && !role.equalsIgnoreCase("USER")) {
            return false;
        }

        if (searchAccount(username) != null) {
            return false;
        }

        if (size == accounts.length) {
            expandCapacity();
        }

        try {

            accounts[size] = new UserAccount(
                    username,
                    password,
                    role,
                    customer
            );

            size++;

            return true;

        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    // Register customer as User
    public boolean registerUser(
            String username,
            String password,
            Customer customer) {

        if (customer == null) {
            return false;
        }

        return createAccount(
                username,
                password,
                "USER",
                customer
        );
    }

    // Search account by username
    public UserAccount searchAccount(String username) {

        if (username == null || username.isBlank()) {
            return null;
        }

        for (int i = 0; i < size; i++) {

            if (accounts[i].getUsername()
                    .equalsIgnoreCase(username.trim())) {

                return accounts[i];
            }
        }

        return null;
    }

    // Login verification
    public UserAccount login(
            String username,
            String password) {

        if (username == null || password == null) {
            return null;
        }

        UserAccount account = searchAccount(username);

        if (account == null) {
            return null;
        }

        if (account.checkPassword(password)) {
            return account;
        }

        return null;
    }

    // Check Admin login
    public boolean isAdminLogin(
            String username,
            String password) {

        UserAccount account = login(username, password);

        return account != null && account.isAdmin();
    }

    // Check User login
    public boolean isUserLogin(
            String username,
            String password) {

        UserAccount account = login(username, password);

        return account != null && account.isUser();
    }

    // Get all accounts
    public UserAccount[] getAllAccounts() {

        UserAccount[] result = new UserAccount[size];

        for (int i = 0; i < size; i++) {
            result[i] = accounts[i];
        }

        return result;
    }

    // Delete account
    public boolean deleteAccount(String username) {

        if (username == null) {
            return false;
        }

        for (int i = 0; i < size; i++) {

            if (accounts[i].getUsername()
                    .equalsIgnoreCase(username.trim())) {

                // Prevent deletion of default Admin
                if (accounts[i].isAdmin()
                        && accounts[i].getUsername()
                        .equalsIgnoreCase("admin")) {
                    return false;
                }

                for (int j = i; j < size - 1; j++) {
                    accounts[j] = accounts[j + 1];
                }

                accounts[size - 1] = null;
                size--;

                return true;
            }
        }

        return false;
    }

    // Total accounts
    public int getAccountCount() {
        return size;
    }

    // Check empty
    public boolean isEmpty() {
        return size == 0;
    }
}
