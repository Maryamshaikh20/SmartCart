
package com.smartcart;

public class UserOrderTrackingManager {

    private OrderHistory orderHistory;
    private OrderTrackingManager orderTrackingManager;

    public UserOrderTrackingManager(
            OrderHistory orderHistory,
            OrderTrackingManager orderTrackingManager) {

        if (orderHistory == null || orderTrackingManager == null) {
            throw new IllegalArgumentException(
                "Order tracking objects cannot be null."
            );
        }

        this.orderHistory = orderHistory;
        this.orderTrackingManager = orderTrackingManager;
    }

    // Search user's order
    public Order searchOrder(String orderId) {

        if (orderId == null || orderId.trim().isEmpty()) {
            return null;
        }

        return orderHistory.searchOrder(orderId.trim());
    }

    // Get order status
    public String getOrderStatus(String orderId) {

        Order order = searchOrder(orderId);

        if (order == null) {
            return "Order not found.";
        }

        return order.getStatus();
    }

    // Get order tracking details
    public String getTrackingDetails(String orderId) {

        Order order = searchOrder(orderId);

        if (order == null) {
            return "Order not found.";
        }

        StringBuilder details = new StringBuilder();

        details.append("========== ORDER TRACKING ==========\n");

        details.append("Order ID: ")
               .append(order.getOrderId())
               .append("\n");

        details.append("Current Status: ")
               .append(order.getStatus())
               .append("\n");

        details.append("Tracking Information: ")
               .append(orderTrackingManager.getTrackingDetails(orderId.trim()))
               .append("\n");

        return details.toString();
    }

    // Check whether order exists
    public boolean orderExists(String orderId) {
        return searchOrder(orderId) != null;
    }
}
