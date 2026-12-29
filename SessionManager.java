
package com.smartcart;

public class SessionManager {

    private static UserAccount currentAccount;

    // Start session after successful login
    public static boolean startSession(UserAccount account) {

        if (account == null) {
            return false;
        }

        currentAccount = account;

        return true;
    }

    // Get currently logged-in account
    public static UserAccount getCurrentAccount() {
        return currentAccount;
    }

    // Get current username
    public static String getCurrentUsername() {

        if (currentAccount == null) {
            return null;
        }

        return currentAccount.getUsername();
    }

    // Get current role
    public static String getCurrentRole() {

        if (currentAccount == null) {
            return null;
        }

        return currentAccount.getRole();
    }

    // Check login status
    public static boolean isLoggedIn() {
        return currentAccount != null;
    }

    // Check Admin session
    public static boolean isAdmin() {

        return currentAccount != null
                && currentAccount.isAdmin();
    }

    // Check User session
    public static boolean isUser() {

        return currentAccount != null
                && currentAccount.isUser();
    }

    // Get logged-in customer's information
    public static Customer getCurrentCustomer() {

        if (currentAccount == null) {
            return null;
        }

        return currentAccount.getCustomer();
    }

    // End session / Logout
    public static void logout() {
        currentAccount = null;
    }
}
