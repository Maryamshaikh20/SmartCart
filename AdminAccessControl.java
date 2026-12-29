
package com.smartcart;

public class AdminAccessControl {

    // Check whether current user is an admin
    public static boolean canAccessAdminPanel() {
        return SessionManager.isLoggedIn()
                && SessionManager.isAdmin();
    }

    // Check product management permission
    public static boolean canManageProducts() {
        return canAccessAdminPanel();
    }

    // Check category management permission
    public static boolean canManageCategories() {
        return canAccessAdminPanel();
    }

    // Check customer management permission
    public static boolean canManageCustomers() {
        return canAccessAdminPanel();
    }

    // Check inventory management permission
    public static boolean canManageInventory() {
        return canAccessAdminPanel();
    }

    // Check order management permission
    public static boolean canManageOrders() {
        return canAccessAdminPanel();
    }

    // Check reports permission
    public static boolean canViewReports() {
        return canAccessAdminPanel();
    }

    // Get access status message
    public static String getAccessMessage() {

        if (canAccessAdminPanel()) {
            return "Admin access granted.";
        }

        return "Access denied. Admin login required.";
    }

    // Prevent unauthorized admin operations
    public static void requireAdminAccess() {

        if (!canAccessAdminPanel()) {
            throw new SecurityException(
                "Unauthorized access. Please login as Admin."
            );
        }
    }
}
