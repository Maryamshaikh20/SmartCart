
package com.smartcart;

public class UserDeliveryManager {

    private DeliveryManager deliveryManager;
    private OrderHistory orderHistory;

    public UserDeliveryManager(
            DeliveryManager deliveryManager,
            OrderHistory orderHistory) {

        if (deliveryManager == null || orderHistory == null) {
            throw new IllegalArgumentException(
                "Manager objects cannot be null."
            );
        }

        this.deliveryManager = deliveryManager;
        this.orderHistory = orderHistory;
    }

    // Search order
    public Order searchOrder(String orderId) {

        if (orderId == null || orderId.trim().isEmpty()) {
            return null;
        }

        return orderHistory.searchOrder(orderId.trim());
    }

    // Check delivery status
    public String getDeliveryStatus(String orderId) {

        if (searchOrder(orderId) == null) {
            return "Order not found.";
        }

        if (!deliveryManager.getOrderId().equalsIgnoreCase(orderId.trim())) {
            return "Delivery tracking is not available for this order.";
        }
        return deliveryManager.getDeliveryStatus();
    }

    // Get delivery details
    public String getDeliveryDetails(String orderId) {

        Order order = searchOrder(orderId);

        if (order == null) {
            return "Order not found.";
        }

        StringBuilder details = new StringBuilder();

        details.append("========== DELIVERY DETAILS ==========\n");
        details.append("Order ID: ").append(orderId).append("\n");
        details.append("Delivery Status: ")
               .append(getDeliveryStatus(orderId)).append("\n");
        details.append("======================================");

        return details.toString();
    }

    // Check order existence
    public boolean orderExists(String orderId) {
        return searchOrder(orderId) != null;
    }
}
