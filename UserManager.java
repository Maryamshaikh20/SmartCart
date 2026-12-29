
package com.smartcart;

public class UserManager {

    private UserAccountManager accountManager;
    private CustomerManager customerManager;

    public UserManager(
            UserAccountManager accountManager,
            CustomerManager customerManager) {

        if (accountManager == null || customerManager == null) {
            throw new IllegalArgumentException(
                    "Managers cannot be null."
            );
        }

        this.accountManager = accountManager;
        this.customerManager = customerManager;
    }

    // Return a clear reason when registration details are invalid.
    public String getRegistrationError(
            String customerId,
            String name,
            String email,
            String phone,
            String username,
            String password) {

        CustomerValidator customerValidator = new CustomerValidator();
        LoginValidator loginValidator = new LoginValidator();

        if (!customerValidator.isValidName(name))
            return "Please enter your full name (at least 2 characters).";
        if (!customerValidator.isValidEmail(email))
            return "Please enter a valid email address, for example name@example.com.";
        if (!customerValidator.isValidPhone(phone))
            return "Please enter a phone number containing 10 to 15 digits (country code is allowed).";
        if (!loginValidator.isValidUsername(username))
            return "Username must be 3-20 characters and contain only letters, numbers, or underscore.";
        if (!loginValidator.isValidPassword(password))
            return "Password must contain at least 6 characters.";
        if (customerId == null || customerId.isBlank())
            return "Customer ID could not be generated. Please try again.";
        if (accountManager.searchAccount(username) != null)
            return "This username is already registered. Please choose another username.";
        if (customerManager.searchByEmail(email) != null)
            return "This email is already registered. Please use another email address.";
        if (customerManager.searchCustomer(customerId) != null)
            return "Customer record already exists. Please try again.";
        return null;
    }

    // Register new User
    public boolean registerUser(
            String customerId,
            String name,
            String email,
            String phone,
            String username,
            String password) {

        if (getRegistrationError(customerId, name, email, phone,
                username, password) != null) {
            return false;
        }

        try {

            Customer customer = new Customer(
                    customerId,
                    name,
                    email,
                    phone
            );

            if (!customerManager.addCustomer(customer)) {
                return false;
            }

            boolean accountCreated =
                    accountManager.registerUser(
                            username,
                            password,
                            customer
                    );

            // Roll back customer if account creation fails
            if (!accountCreated) {
                customerManager.deleteCustomer(customerId);
                return false;
            }

            return true;

        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    // User login
    public UserAccount loginUser(
            String username,
            String password) {

        UserAccount account =
                accountManager.login(username, password);

        if (account == null || !account.isUser()) {
            return null;
        }

        SessionManager.startSession(account);

        return account;
    }

    // Check User login
    public boolean isUserLoggedIn() {
        return SessionManager.isUser();
    }

    // Get current User
    public UserAccount getCurrentUser() {

        if (!SessionManager.isUser()) {
            return null;
        }

        return SessionManager.getCurrentAccount();
    }

    // Get current customer's profile
    public Customer getCurrentCustomer() {

        if (!SessionManager.isUser()) {
            return null;
        }

        return SessionManager.getCurrentCustomer();
    }

    // User logout
    public void logoutUser() {

        if (SessionManager.isUser()) {
            SessionManager.logout();
        }
    }

    // Get total registered customers
    public int getTotalUsers() {
        return customerManager.getCustomerCount();
    }
}
