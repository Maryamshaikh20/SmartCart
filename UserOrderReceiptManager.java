
package com.smartcart;

public class UserOrderReceiptManager {

    private OrderHistory orderHistory;
    private OrderReceipt orderReceipt;

    public UserOrderReceiptManager(
            OrderHistory orderHistory,
            OrderReceipt orderReceipt) {

        if (orderHistory == null || orderReceipt == null) {
            throw new IllegalArgumentException(
                "Order managers cannot be null."
            );
        }

        this.orderHistory = orderHistory;
        this.orderReceipt = orderReceipt;
    }

    // Search order
    public Order searchOrder(String orderId) {

        if (orderId == null || orderId.trim().isEmpty()) {
            return null;
        }

        return orderHistory.searchOrder(orderId.trim());
    }

    // Generate order receipt
    public String generateReceipt(String orderId) {

        Order order = searchOrder(orderId);

        if (order == null) {
            return "Order not found.";
        }

        return orderReceipt.generateReceipt(order);
    }

    // Check whether order exists
    public boolean orderExists(String orderId) {
        return searchOrder(orderId) != null;
    }

    // Get total orders
    public int getTotalOrders() {
        return orderHistory.getOrderCount();
    }
}
