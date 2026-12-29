
package com.smartcart;

public class OrderStatusManager {

    private OrderHistory orderHistory;

    public OrderStatusManager(OrderHistory orderHistory) {

        if (orderHistory == null) {
            throw new IllegalArgumentException(
                    "OrderHistory cannot be null."
            );
        }

        this.orderHistory = orderHistory;
    }

    // Update order status
    public boolean updateOrderStatus(String orderId, String newStatus) {

        if (orderId == null || orderId.trim().isEmpty()
                || newStatus == null || newStatus.trim().isEmpty()) {
            return false;
        }

        orderId = orderId.trim();
        newStatus = newStatus.trim();

        Order order = orderHistory.searchOrder(orderId);

        if (order == null || !isValidStatus(newStatus)) {
            return false;
        }

        order.setStatus(normalizeStatus(newStatus));

        return true;
    }

    // Check valid order status
    private boolean isValidStatus(String status) {

        return status.equalsIgnoreCase("Pending")
                || status.equalsIgnoreCase("Processing")
                || status.equalsIgnoreCase("Completed")
                || status.equalsIgnoreCase("Cancelled");
    }

    // Normalize order status
    private String normalizeStatus(String status) {

        if (status.equalsIgnoreCase("Pending")) {
            return "Pending";
        }

        if (status.equalsIgnoreCase("Processing")) {
            return "Processing";
        }

        if (status.equalsIgnoreCase("Completed")) {
            return "Completed";
        }

        return "Cancelled";
    }

    // Get order status
    public String getOrderStatus(String orderId) {

        if (orderId == null || orderId.trim().isEmpty()) {
            return "Invalid order ID.";
        }

        Order order = orderHistory.searchOrder(orderId.trim());

        if (order == null) {
            return "Order not found.";
        }

        return order.getStatus();
    }

    // Check whether order is completed
    public boolean isOrderCompleted(String orderId) {

        return "Completed".equalsIgnoreCase(
                getOrderStatus(orderId)
        );
    }

    // Check whether order is cancelled
    public boolean isOrderCancelled(String orderId) {

        return "Cancelled".equalsIgnoreCase(
                getOrderStatus(orderId)
        );
    }
}
