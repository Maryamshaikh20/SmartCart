
package com.smartcart;

public class UserAccessControl {

    // Check whether current user is a registered user
    public static boolean canAccessUserPanel() {

        return SessionManager.isLoggedIn()
                && SessionManager.isUser();
    }

    // Check shopping permission
    public static boolean canShop() {
        return canAccessUserPanel();
    }

    // Check cart permission
    public static boolean canManageCart() {
        return canAccessUserPanel();
    }

    // Check checkout permission
    public static boolean canCheckout() {
        return canAccessUserPanel();
    }

    // Check wishlist permission
    public static boolean canManageWishlist() {
        return canAccessUserPanel();
    }

    // Check recommendation permission
    public static boolean canViewRecommendations() {
        return canAccessUserPanel();
    }

    // Check order history permission
    public static boolean canViewOrderHistory() {
        return canAccessUserPanel();
    }

    // Check profile permission
    public static boolean canManageProfile() {
        return canAccessUserPanel();
    }

    // Check Contact Us permission
    public static boolean canViewContactUs() {
        return canAccessUserPanel();
    }

    // Get access message
    public static String getAccessMessage() {

        if (canAccessUserPanel()) {
            return "User access granted.";
        }

        return "Access denied. Please login as a User.";
    }

    // Prevent unauthorized user operations
    public static void requireUserAccess() {

        if (!canAccessUserPanel()) {
            throw new SecurityException(
                "Unauthorized access. User login required."
            );
        }
    }
}
