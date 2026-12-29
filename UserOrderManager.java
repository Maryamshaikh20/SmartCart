
package com.smartcart;

public class UserOrderManager {

    private OrderManager orderManager;
    private OrderHistory orderHistory;
    private ShoppingCart shoppingCart;
    private OrderValidator orderValidator;

    public UserOrderManager(
            OrderManager orderManager,
            OrderHistory orderHistory,
            ShoppingCart shoppingCart,
            OrderValidator orderValidator) {

        if (orderManager == null
                || orderHistory == null
                || shoppingCart == null
                || orderValidator == null) {

            throw new IllegalArgumentException(
                "Order management objects cannot be null."
            );
        }

        this.orderManager = orderManager;
        this.orderHistory = orderHistory;
        this.shoppingCart = shoppingCart;
        this.orderValidator = orderValidator;
    }

    // Place a new order
    public Order placeOrder() {

        if (shoppingCart.isEmpty()) {
            return null;
        }

        if (!orderValidator.canPlaceOrder(shoppingCart)) {
            return null;
        }

        return orderManager.createOrder(shoppingCart);
    }

    // Get all completed orders
    public Order[] getOrderHistory() {
        return orderHistory.getAllOrders();
    }

    // Search order by ID
    public Order searchOrder(String orderId) {

        if (orderId == null || orderId.trim().isEmpty()) {
            return null;
        }

        return orderHistory.searchOrder(orderId.trim());
    }

    // Get total orders
    public int getTotalOrders() {
        return orderHistory.getOrderCount();
    }

    // Get total amount spent
    public double getTotalSpent() {
        return orderHistory.getTotalSpent();
    }

    // Check order history
    public boolean hasOrderHistory() {
        return !orderHistory.isEmpty();
    }

    // Generate order history report
    public String generateOrderHistoryReport() {

        StringBuilder report = new StringBuilder();

        report.append("========== MY ORDER HISTORY ==========\n");

        report.append("Total Orders: ")
              .append(getTotalOrders())
              .append("\n");

        report.append("Total Spent: Rs. ")
              .append(String.format("%.2f", getTotalSpent()))
              .append("\n\n");

        for (Order order : getOrderHistory()) {

            if (order != null) {
                report.append("Order ID: ")
                      .append(order.getOrderId())
                      .append("\n");

                report.append("Status: ")
                      .append(order.getStatus())
                      .append("\n");

                report.append("-------------------------------------\n");
            }
        }

        return report.toString();
    }
}
