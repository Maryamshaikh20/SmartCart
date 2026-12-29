
package com.smartcart;

public class AdminManager {

    private UserAccountManager accountManager;

    public AdminManager(UserAccountManager accountManager) {

        if (accountManager == null) {
            throw new IllegalArgumentException(
                    "Account manager cannot be null."
            );
        }

        this.accountManager = accountManager;
    }

    // Verify Admin login
    public UserAccount loginAdmin(
            String username,
            String password) {

        UserAccount account =
                accountManager.login(username, password);

        if (account == null || !account.isAdmin()) {
            return null;
        }

        SessionManager.startSession(account);

        return account;
    }

    // Create another Admin account
    public boolean createAdmin(
            String username,
            String password) {

        return accountManager.createAccount(
                username,
                password,
                "ADMIN",
                null
        );
    }

    // Check whether Admin is logged in
    public boolean isAdminLoggedIn() {
        return SessionManager.isAdmin();
    }

    // Get current Admin account
    public UserAccount getCurrentAdmin() {

        if (!SessionManager.isAdmin()) {
            return null;
        }

        return SessionManager.getCurrentAccount();
    }

    // Admin logout
    public void logoutAdmin() {

        if (SessionManager.isAdmin()) {
            SessionManager.logout();
        }
    }

    // Get total accounts
    public int getTotalAccounts() {
        return accountManager.getAccountCount();
    }
}
