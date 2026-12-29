
package com.smartcart;

public class UserDashboardStatistics {

    private ShoppingCart shoppingCart;
    private Wishlist wishlist;
    private OrderHistory orderHistory;

    public UserDashboardStatistics(
            ShoppingCart shoppingCart,
            Wishlist wishlist,
            OrderHistory orderHistory) {

        if (shoppingCart == null
                || wishlist == null
                || orderHistory == null) {

            throw new IllegalArgumentException(
                "Dashboard objects cannot be null."
            );
        }

        this.shoppingCart = shoppingCart;
        this.wishlist = wishlist;
        this.orderHistory = orderHistory;
    }

    // Get cart item count
    public int getCartItemCount() {
        return shoppingCart.getItemCount();
    }

    // Get cart total
    public double getCartTotal() {
        return shoppingCart.getTotal();
    }

    // Get wishlist count
    public int getWishlistCount() {
        return wishlist.getSize();
    }

    // Get total orders
    public int getTotalOrders() {
        return orderHistory.getOrderCount();
    }

    // Get total spending
    public double getTotalSpent() {
        return orderHistory.getTotalSpent();
    }

    // Check whether cart is empty
    public boolean isCartEmpty() {
        return shoppingCart.isEmpty();
    }

    // Check whether wishlist is empty
    public boolean isWishlistEmpty() {
        return wishlist.getSize() == 0;
    }

    // Generate user dashboard report
    public String generateDashboardReport() {

        StringBuilder report = new StringBuilder();

        report.append("========== USER DASHBOARD ==========\n");

        report.append("Cart Items: ")
              .append(getCartItemCount())
              .append("\n");

        report.append("Cart Total: Rs. ")
              .append(String.format("%.2f", getCartTotal()))
              .append("\n");

        report.append("Wishlist Items: ")
              .append(getWishlistCount())
              .append("\n");

        report.append("Total Orders: ")
              .append(getTotalOrders())
              .append("\n");

        report.append("Total Spent: Rs. ")
              .append(String.format("%.2f", getTotalSpent()))
              .append("\n");

        return report.toString();
    }
}
